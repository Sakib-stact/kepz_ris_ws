package com.ati.kepz.service.impl;

import com.ati.kepz.db.DBC;
import com.ati.kepz.model.PatientInfo;
import com.ati.kepz.service.LoginService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.sql.*;
import java.util.prefs.Preferences;

@Service
@Slf4j
public class LoginServiceImpl implements LoginService {

    @Override
    public PatientInfo checkAuthentication(String userId, String userPassword) {

        PatientInfo pi=new PatientInfo();
        try( Connection con= DBC.createCp();){
            String loginQuery = "select emp_no,company_no,dept_no,EMP_NAME,security_word "
                    + " from hr_employee where upper(user_name)=upper('"+ userId +"')"
                    + " and security_word= pkg_password.encrypt_passmd5('"+ userPassword +"')"
                    + " and nvl(active_status,'@')='Y'";
//            System.out.println(loginQuery);
//            System.out.println("Password :"+userPassword );

            Statement st=con.createStatement();
            ResultSet rs = st.executeQuery(loginQuery);
            while (rs.next()) {
                pi=new PatientInfo();
                pi.setEmpNo(rs.getString(1));
//                pi.setDeptNo(rs.getString(2));
            }
        }catch (Exception e){
            e.printStackTrace();
        }
      /*  finally {
            try {
                con.close();
                System.out.println("")
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        }*/
        return pi;
    }

    @Override
    public void updateData(String employeeId) {
//        Connection con=DBC.createCp();
        try(Connection con= DBC.createCp();) {
            String query="update hr_employee set LOGEMP_NO =? where EMP_NO=?";

            PreparedStatement prst=con.prepareStatement(query);
            prst.setString(1,"");
            prst.setString(2,employeeId);
            prst.executeUpdate();
            log.info("UPdate query : "+query);

        }catch (SQLException ex){
            ex.printStackTrace();
        }
//        finally {
//            try {
//                con.close();
//            } catch (SQLException e) {
//                throw new RuntimeException(e);
//            }
//        }
    }
}
