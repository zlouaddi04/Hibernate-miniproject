package WEB;

import DAO.HibernateUtil;
import ENTITY.Employe;
import ENTITY.Machine;
import ENTITY.Panne;
import METIER.ServiceMetier;
import org.hibernate.Session;

import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

public class HelloServlet extends HttpServlet {

    // Show login page initially
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Add this temporary code to your HelloServlet doGet() method
        try {
            Employe employe = new Employe("ali@gmail.com","ali","0000","dev");
            ServiceMetier.addEmployee(employe);
            System.out.println("User added successfully ");
        } catch (Exception e) {
            System.out.println("User not added successfully ");
            e.printStackTrace();
        }
        try {
            Machine machine= new Machine("D123","cafe","cuisine");
            ServiceMetier.addMachine(machine);
            System.out.println("machine added successfully ");
        } catch (Exception e) {
            System.out.println("machine not added successfully ");
            e.printStackTrace();
        }
        request.getRequestDispatcher("login.jsp").forward(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");

        if ("login".equals(action)) {
            handleLogin(request, response);
        } else if ("addPanne".equals(action)) {
            handleAddPanne(request, response);
        } else {
            request.getRequestDispatcher("login.jsp").forward(request, response);
        }
    }

    private void handleLogin(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            String email = request.getParameter("email");
            String motPasse = request.getParameter("motPasse");

            // DELEGATE TO SERVICE METIER
            boolean loginSuccess = ServiceMetier.authentifierEmploye(email, motPasse);

            if (loginSuccess) {
                // DELEGATE TO SERVICE METIER
                Employe employe = ServiceMetier.getEmployeByEmail(email);
                List<Panne> pannesNonResolues = ServiceMetier.getPannePersonneNonResolu(email);
                List<Machine> machines = ServiceMetier.getAllMachine();

                // Store in session/request
                HttpSession session = request.getSession();
                session.setAttribute("employe", employe);
                request.setAttribute("pannesNonResolues", pannesNonResolues);
                request.setAttribute("machines", machines);

                request.getRequestDispatcher("declaration.jsp").forward(request, response);
            } else {
                request.setAttribute("error", "Invalid email or password");
                request.getRequestDispatcher("login.jsp").forward(request, response);
            }

        } catch (Exception e) {
            request.setAttribute("error", "Login error: " + e.getMessage());
            request.getRequestDispatcher("login.jsp").forward(request, response);
        }
    }

    private void handleAddPanne(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            HttpSession session = request.getSession();
            Employe employe = (Employe) session.getAttribute("employe");

            if (employe == null) {
                response.sendRedirect("login.jsp");
                return;
            }

            String idMachine = request.getParameter("machine");
            String descriptif = request.getParameter("descriptif");


            boolean success = ServiceMetier.declarerPanne(employe.getEmail(), idMachine, descriptif);

            if (success) {

                List<Panne> pannesNonResolues = ServiceMetier.getPannePersonneNonResolu(employe.getEmail());
                List<Machine> machines = ServiceMetier.getAllMachine();

                request.setAttribute("pannesNonResolues", pannesNonResolues);
                request.setAttribute("machines", machines);
                request.setAttribute("message", "Panne declared successfully!");
            } else {
                request.setAttribute("error", "Failed to declare panne");
            }

            request.getRequestDispatcher("declaration.jsp").forward(request, response);

        } catch (Exception e) {
            request.setAttribute("error", "Error declaring panne: " + e.getMessage());
            request.getRequestDispatcher("declaration.jsp").forward(request, response);
        }
    }
}