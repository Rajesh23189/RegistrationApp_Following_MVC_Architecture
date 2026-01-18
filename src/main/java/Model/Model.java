package Model;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Date;
public class Model {

    private String full_name;
    private String phone_num;
    private  Date service_date;
    private String car_make;
    private String car_model;
    private String service_type;
    private String notes;
    private  Connection connection = null;
    private PreparedStatement prepareStatement = null;
    private int effect_row_after_update;

    public Model()
    {

    }




    public String getFull_name() {
        return full_name;
    }
    public void setFull_name(String full_name) {
        this.full_name = full_name;
    }



    public String getPhone_num() {
        return phone_num;
    }
    public void setPhone_num(String phone_num) {
        this.phone_num = phone_num;
    }



    public Date getService_date() {
        return service_date;
    }
    public void setService_date(Date service_date) {
        this.service_date = service_date;
    }



    public String getCar_make() {
        return car_make;
    }
    public void setCar_make(String car_make) {
        this.car_make = car_make;
    }



    public String getCar_model() {
        return car_model;
    }
    public void setCar_model(String car_model) {
        this.car_model = car_model;
    }



    public String getService_type() {
        return service_type;
    }
    public void setService_type(String service_type) {
        this.service_type = service_type;
    }



    public String getnotes() {
        return notes;
    }
    public void setnotes(String extra_request) {
        this.notes = notes;
    }



    public int register()
    {
        try
        {
            connection =  JDBC_Util_Class.getDBConnection();
            prepareStatement  = connection.prepareStatement(
                         "INSERT INTO  Registration(full_name,phone_num,service_date,car_make,car_model,service_type,notes) VALUES(?,?,?,?,?,?,?)"
            );
            prepareStatement.setString(1,full_name);
            prepareStatement.setString(2,phone_num);
            prepareStatement.setDate(3,(java.sql.Date)service_date);
            prepareStatement.setString(4,car_make);
            prepareStatement.setString(5,car_model);
            prepareStatement.setString(6,service_type);
            prepareStatement.setString(7,notes);
            effect_row_after_update = prepareStatement.executeUpdate();
            System.out.println(effect_row_after_update);
            prepareStatement.close();
        }
        catch (SQLException e)
        {
            e.printStackTrace();
        }
        finally {
            try
            {
                JDBC_Util_Class.closeConnection(connection,prepareStatement);
            }
            catch (SQLException e)
            {
                e.printStackTrace();
            }
        }
        return effect_row_after_update;
    }



    @Override
    public String toString() {
        return
                "full_name='" + full_name + '\'' +
                        ", phone_num='" + phone_num + '\'' +
                        ", date=" + service_date +
                        ", car_model='" + car_model + '\'' +
                        ", service_type='" + service_type + '\'' +
                        ", extra_request='" + notes;
    }
}
