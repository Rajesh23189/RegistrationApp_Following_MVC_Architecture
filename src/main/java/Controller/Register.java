package Controller;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import Model.Model;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.Date;


@WebServlet("/Register")
public class Register extends HttpServlet {

     protected  void service(HttpServletRequest request , HttpServletResponse response)
    {
         String full_name = request.getParameter("full_name");
         String  phone_num = request.getParameter("phone_num");
         Date date = java.sql.Date.valueOf(request.getParameter("service_date"));
         String car_make = request.getParameter("car_make");
         String car_model = request.getParameter("car_model");
         String service_type = request.getParameter("service_type");
         String notes = request.getParameter("notes");


         //Insert Model
        Model model = new Model();
        model.setFull_name(full_name);
        model.setPhone_num(phone_num);
        model.setService_date(date);
        model.setCar_make(car_make);
        model.setCar_model(car_model);
        model.setService_type(service_type);
        model.setnotes(notes);


        HttpSession session = request.getSession();
        session.setAttribute("fullname",full_name);
        session.setMaxInactiveInterval(100000);
        try
        {
            int row =  model.register();

            if(row == 0)
            {
                response.sendRedirect("/RegistrationApp_Following_MVC_Architecture/failure.jsp");
            }
            else
            {
                 response.sendRedirect("/RegistrationApp_Following_MVC_Architecture/success.jsp");
            }
        }
        catch (IOException e)
        {
            e.printStackTrace();
        }





    }
}
