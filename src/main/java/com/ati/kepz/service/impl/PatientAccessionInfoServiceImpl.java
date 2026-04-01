package com.ati.kepz.service.impl;

import com.ati.kepz.db.DBC;
import com.ati.kepz.model.PatientAccessionInfo;
import com.ati.kepz.service.PatientAccessionInfoService;
import lombok.extern.slf4j.Slf4j;
import org.hibernate.annotations.processing.SQL;
import org.springframework.stereotype.Service;

import javax.swing.plaf.nimbus.State;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

@Service
@Slf4j
public class PatientAccessionInfoServiceImpl implements PatientAccessionInfoService {

    @Override
    public List<PatientAccessionInfo> DbPacsControllers(String accessionNo){
        List<PatientAccessionInfo> accessionInfos = new ArrayList<>();
//        Connection con= DBC.createPsCp();
        try (Connection con= DBC.createCp();){
            String query="SELECT accession_no, Storage_path from "
                    + " vw_pacsviewchd where accession_no  =   '"+accessionNo+"'";
            //String query="SELECT '24120100570449' accession_no, '\\\\192.168.0.24\\pac_image\\350D9491\\BE71A934' Storage_path";
            log.info("Q : "+query);

            Statement st=con.createStatement();
            ResultSet rs=st.executeQuery(query);
            while (rs.next()){
                PatientAccessionInfo pai=new PatientAccessionInfo();
                pai.setAccessionNo(rs.getString("accession_no"));
                pai.setStoragePath(rs.getString("Storage_path"));
                log.info("Location "+ pai.getStrlocation());
                accessionInfos.add(pai);
            }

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
        return accessionInfos;
    }
}
