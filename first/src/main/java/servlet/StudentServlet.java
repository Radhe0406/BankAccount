package servlet;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import dao.StudentDAO;
import dao.TransactionDAO;
import model.Student;
import model.Transaction;

@WebServlet("/StudentServlet")
public class StudentServlet extends HttpServlet {

    private StudentDAO dao = new StudentDAO();
    private TransactionDAO tdao = new TransactionDAO();

    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        String action = req.getParameter("action");
        HttpSession session = req.getSession();

        try {

            // 🔹 LOGIN
            if ("login".equals(action)) {

                String acc = req.getParameter("accountNumber");
                String pass = req.getParameter("password");

                Student user = dao.getByAccountNumber(acc);

                // check lock
                if (user != null && user.getLockUntil() != null &&
                    user.getLockUntil().after(new java.sql.Timestamp(System.currentTimeMillis()))) {

                    res.sendRedirect("index.jsp?error=locked");
                    return;
                }

                user = dao.login(acc, pass);

                if (user != null) {
                    session.setAttribute("loggedInUser", user);
                    res.sendRedirect("viewStudent.jsp");
                } else {
                    res.sendRedirect("index.jsp?error=invalid");
                }
            }

            // 🔹 CREATE ACCOUNT
            else if ("create".equals(action)) {

                String name = req.getParameter("name");
                String email = req.getParameter("email");
                String password = req.getParameter("password");
                String pin = req.getParameter("pin");

                // password validation
                if (!password.matches("^(?=.*[A-Z])(?=.*[a-z])(?=.*\\d)(?=.*[@#$%^&+=]).{6,}$")) {
                    res.sendRedirect("addStudent.jsp?error=weakpass");
                    return;
                }

                // pin validation (exact 4 digits)
                if (!pin.matches("\\d{4}")) {
                    res.sendRedirect("addStudent.jsp?error=invalidpin");
                    return;
                }

                String accNumber = dao.generateAccountNumber();

                Student s = new Student(accNumber, name, email, password, pin, 5000.0);
                dao.saveStudent(s);

                res.sendRedirect("index.jsp?msg=created&acc=" + accNumber);
            }

            // 🔹 DEPOSIT
            else if ("deposit".equals(action)) {

                Student user = (Student) session.getAttribute("loggedInUser");

                if (user == null) {
                    res.sendRedirect("index.jsp");
                    return;
                }

                double amount = Double.parseDouble(req.getParameter("amount"));
                String pin = req.getParameter("pin");

                if (amount <= 0) {
                    res.sendRedirect("edit.jsp?type=deposit&error=invalid");
                    return;
                }

                if (!dao.verifyPin(user, pin)) {
                    res.sendRedirect("edit.jsp?type=deposit&error=pin");
                    return;
                }

                double newBalance = user.getBalance() + amount;

                dao.updateBalance(user.getId(), newBalance);
                user.setBalance(newBalance);

                tdao.addTransaction(
                        new Transaction(user.getAccountNumber(),
                                        user.getAccountNumber(),
                                        amount,
                                        "DEPOSIT"));

                res.sendRedirect("viewStudent.jsp?msg=success");
            }

            // 🔹 TRANSFER
            else if ("transfer".equals(action)) {

                Student sender = (Student) session.getAttribute("loggedInUser");

                if (sender == null) {
                    res.sendRedirect("index.jsp");
                    return;
                }

                String receiverAcc = req.getParameter("receiverAccount");
                double amount = Double.parseDouble(req.getParameter("amount"));
                String pin = req.getParameter("pin");

                if (amount <= 0) {
                    res.sendRedirect("edit.jsp?type=transfer&error=invalid");
                    return;
                }

                if (!dao.verifyPin(sender, pin)) {
                    res.sendRedirect("edit.jsp?type=transfer&error=pin");
                    return;
                }

                if (sender.getBalance() - amount < 2000) {
                    res.sendRedirect("edit.jsp?type=transfer&error=minbalance");
                    return;
                }

                if (receiverAcc.equals(sender.getAccountNumber())) {
                    res.sendRedirect("edit.jsp?type=transfer&error=self");
                    return;
                }

                Student receiver = dao.getByAccountNumber(receiverAcc);

                if (receiver == null) {
                    res.sendRedirect("edit.jsp?type=transfer&error=nouser");
                    return;
                }

                dao.updateBalance(sender.getId(), sender.getBalance() - amount);
                dao.updateBalance(receiver.getId(), receiver.getBalance() + amount);

                sender.setBalance(sender.getBalance() - amount);

                tdao.addTransaction(
                        new Transaction(sender.getAccountNumber(),
                                        receiverAcc,
                                        amount,
                                        "TRANSFER"));

                res.sendRedirect("viewStudent.jsp?msg=success");
            }

            else {
                res.sendRedirect("index.jsp");
            }

        } catch (Exception e) {
            e.printStackTrace();
            res.sendRedirect("index.jsp?error=server");
        }
    }

    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        String action = req.getParameter("action");

        if ("logout".equals(action)) {
            req.getSession().invalidate();
            res.sendRedirect("index.jsp");
        } else {
            res.sendRedirect("index.jsp");
        }
    }
}