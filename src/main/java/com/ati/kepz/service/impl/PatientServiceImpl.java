package com.ati.kepz.service.impl;

import com.ati.kepz.db.DBC;
import com.ati.kepz.model.PatientInfo;
import com.ati.kepz.service.PatientService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@Service
@Slf4j
public class PatientServiceImpl implements PatientService {

    @Override
    public List<PatientInfo> getPatientinfos() {
        List<PatientInfo> list=new ArrayList<>();
//        Connection con= DBC.createCp();
        try(Connection con= DBC.createCp();){
            String query="SELECT PRIORITY, VOUCHER_NO,ACCESSION_NO, DELIVERY_DT, REG_NO,PATIENTNAME, ADMISSION_NO, TEST_NO, VOUCHER_DT, TEST_NAME,SC_DT,  RESULT_CHECK " +
                    "         FROM ( " +
                    "SELECT A.PRIORITY, " +
                    "       A.VOUCHER_NO, " +
                    "       A.ACCESSION_NO, " +
                    "       A.DELIVERY_DT, " +
                    "       REG_NO, " +
                    "      NVL( FNC_PATIENTNAME (REG_NO),'N/A') PATIENTNAME, " +
                    "       ADMISSION_NO, " +
                    "       A.TEST_NO, " +
                    "       (SELECT TO_CHAR(VOUCHER_DT, 'RRRR-MM-DD') FROM FN_VOUCHERMST WHERE VOUCHER_NO = A.VOUCHER_NO)  VOUCHER_DT, " +
                    "       FNC_ITEMNAME (A.TEST_NO) TEST_NAME, " +
                    "       SC_DT, " +
                    "       (SELECT COUNT (1) " +
                    "          FROM DC_IMAGEDYNAMICTESTRESULT " +
                    "         WHERE ACCESSION_NO = A.ACCESSION_NO AND FINAL_FLAG = 'Y')     RESULT_CHECK " +
                    "  FROM DC_MODALITYAPPOINTMENT A " +
                    " WHERE A.ACCESSION_NO IS NOT NULL AND  TO_CHAR (VOUCHER_DT, 'RRRR-MM-DD') = TO_CHAR (SYSDATE,'RRRR-MM-DD'))" +
                    " WHERE RESULT_CHECK=0  " ;
                    //" AND VOUCHER_NO IN (SELECT VOUCHER_NO FROM EH_PRESCPOE WHERE CONSULT_BY = ) ";
//                    "  ORDER BY VOUCHER_DT DESC, VOUCHER_NO ASC ";

            log.info(query);
            Statement st=con.createStatement();
            ResultSet rs=st.executeQuery(query);
            while (rs.next()){
                PatientInfo pi=new PatientInfo();
                pi.setVoucherDate(rs.getString(9));
                pi.setVoucherNo(rs.getString(2));
                pi.setAccessionNo(rs.getString(3));
                pi.setTestName(rs.getString(10));
                pi.setRegNo(rs.getString(5));
                pi.setPatientName(rs.getString(6));
                pi.setNoCheck("No");
                list.add(pi);
            }

        }catch (Exception e){
            e.printStackTrace();
        }
//        finally {
//            try {
//                con.close();
//            } catch (SQLException e) {
//                throw new RuntimeException(e);
//            }
//        }
        return list;
    }

    @Override
    public List<PatientInfo> getSearchinfos(String parameter1, String startDate, String endDate) {
//        Connection con= DBC.createCp();
        List<PatientInfo> list=new ArrayList<>();
        try(Connection con= DBC.createCp();){
            String query="SELECT PRIORITY, VOUCHER_NO,ACCESSION_NO, DELIVERY_DT, REG_NO,PATIENTNAME, ADMISSION_NO, TEST_NO, TRUNC(VOUCHER_DT) AS VOUCHER_DT, TEST_NAME,SC_DT,  RESULT_CHECK " +
                    "         FROM ( " +
                    "SELECT A.PRIORITY, " +
                    "       A.VOUCHER_NO, " +
                    "       A.ACCESSION_NO, " +
                    "       A.DELIVERY_DT, " +
                    "       REG_NO, " +
                    "        NVL( FNC_PATIENTNAME (REG_NO),'N/A') PATIENTNAME, " +
                    "       ADMISSION_NO, " +
                    "       A.TEST_NO, " +
                    "       (SELECT TO_DATE (VOUCHER_DT, 'DD/MM/RRRR') FROM FN_VOUCHERMST WHERE VOUCHER_NO = A.VOUCHER_NO)  VOUCHER_DT, " +
                    "       FNC_ITEMNAME (A.TEST_NO) TEST_NAME, " +
                    "       SC_DT, " +
                    "       (SELECT COUNT (1) " +
                    "          FROM DC_IMAGEDYNAMICTESTRESULT " +
                    "         WHERE ACCESSION_NO = A.ACCESSION_NO AND FINAL_FLAG = 'Y')     RESULT_CHECK " +
                    "  FROM DC_MODALITYAPPOINTMENT A " +
                    " WHERE A.ACCESSION_NO IS NOT NULL)" +
                    " WHERE RESULT_CHECK=0 ";
            if (parameter1 != null && !parameter1.isEmpty()) {
                query += " AND (UPPER(voucher_no) like UPPER( '%" + parameter1.trim() + "%') "
                        + " OR UPPER(PATIENTNAME) LIKE  UPPER( '%" + parameter1.trim() + "%') "
                        + " OR UPPER(REG_NO) LIKE  UPPER( '%" + parameter1.trim() + "%') "
                        + " OR UPPER(test_name) LIKE  UPPER( '%" + parameter1.trim() + "%')) ";
            }
            if (startDate != null && !startDate.isEmpty()) {
                query += " AND  TO_DATE (VOUCHER_DT,'DD/MM/RRRR')  BETWEEN  TO_DATE ('" + startDate + "','DD/MM/RRRR')";

            }
            if (endDate != null && !endDate.isEmpty()) {
                query += " AND TO_DATE ('" + endDate + "','DD/MM/RRRR') ";
            }
            query += " ORDER BY TRUNC(VOUCHER_DT) DESC, VOUCHER_NO ASC";
            log.info("Search patient Infos(Pending) : " + query);

            Statement st=con.createStatement();
            ResultSet rs=st.executeQuery(query);
            while (rs.next()){
                PatientInfo pi=new PatientInfo();
                pi.setVoucherDate(rs.getString(9));
                pi.setVoucherNo(rs.getString(2));
                pi.setAccessionNo(rs.getString(3));
                pi.setTestName(rs.getString(10));
                pi.setRegNo(rs.getString(5));
                pi.setPatientName(rs.getString(6));
                pi.setNoCheck("No");
                list.add(pi);
            }

        }catch (Exception e){
            e.printStackTrace();
        }
//        finally {
//            try {
//                con.close();
//            } catch (SQLException e) {
//                throw new RuntimeException(e);
//            }
//        }
        return list;
    }

    @Override
    public List<PatientInfo> getCompleteSearchinfos(String parameter1, String startDate, String endDate) {
//        Connection con=DBC.createCp();
        List<PatientInfo> list=new ArrayList<>();
        try(Connection con= DBC.createCp();){
            String query="SELECT PRIORITY, VOUCHER_NO,ACCESSION_NO, DELIVERY_DT, REG_NO,PATIENTNAME, ADMISSION_NO, TEST_NO, TRUNC(VOUCHER_DT) AS VOUCHER_DT, TEST_NAME,SC_DT,  RESULT_CHECK " +
                    "         FROM ( " +
                    "SELECT A.PRIORITY, " +
                    "       A.VOUCHER_NO, " +
                    "       A.ACCESSION_NO, " +
                    "       A.DELIVERY_DT, " +
                    "       REG_NO, " +
                    "        NVL( FNC_PATIENTNAME (REG_NO),'N/A') PATIENTNAME, " +
                    "       ADMISSION_NO, " +
                    "       A.TEST_NO, " +
                    "       (SELECT TO_DATE (VOUCHER_DT, 'DD/MM/RRRR') FROM FN_VOUCHERMST WHERE VOUCHER_NO = A.VOUCHER_NO)  VOUCHER_DT, " +
                    "       FNC_ITEMNAME (A.TEST_NO) TEST_NAME, " +
                    "       SC_DT, " +
                    "       (SELECT COUNT (1) " +
                    "          FROM DC_IMAGEDYNAMICTESTRESULT " +
                    "         WHERE ACCESSION_NO = A.ACCESSION_NO AND FINAL_FLAG = 'Y')     RESULT_CHECK " +
                    "  FROM DC_MODALITYAPPOINTMENT A " +
                    " WHERE A.ACCESSION_NO IS NOT NULL)" +
                    " WHERE RESULT_CHECK=1 ";
            if (parameter1 != null && !parameter1.isEmpty()) {

                query += " AND (UPPER(voucher_no) like UPPER( '%" + parameter1.trim() + "%') "
                        + " OR UPPER(PATIENTNAME) LIKE  UPPER( '%" + parameter1.trim() + "%') "
                        + " OR UPPER(REG_NO) LIKE  UPPER( '%" + parameter1.trim() + "%') "
                        + " OR UPPER(test_name) LIKE  UPPER( '%" + parameter1.trim() + "%')) ";
            }
            //  AND  TO_DATE (VOUCHER_DT,'DD/MM/RRRR')  BETWEEN  TO_DATE (:P_DATE1,'DD/MM/RRRR') AND TO_DATE (:P_DATE2,'DD/MM/RRRR')
            if (startDate != null && !startDate.isEmpty()) {
                query += " AND  TO_DATE (VOUCHER_DT,'DD/MM/RRRR')  BETWEEN  TO_DATE ('" + startDate + "','DD/MM/RRRR')";

            }
            if (endDate != null && !endDate.isEmpty()) {
                query += " AND TO_DATE ('" + endDate + "','DD/MM/RRRR') ";
            }
            query += " ORDER BY TRUNC(VOUCHER_DT) DESC, VOUCHER_NO ASC";
            log.info("search patient Infos(Complete) : " + query);

            Statement st= con.createStatement();
            ResultSet rs=st.executeQuery(query);
            while (rs.next()){
                PatientInfo pi=new PatientInfo();
                pi.setVoucherDate(rs.getString(9));
                pi.setVoucherNo(rs.getString(2));
                pi.setAccessionNo(rs.getString(3));
                pi.setTestName(rs.getString(10));
                pi.setRegNo(rs.getString(5));
                pi.setPatientName(rs.getString(6));
                pi.setNoCheck("Yes");
                list.add(pi);
            }

        }catch (Exception e){
            e.printStackTrace();
        }
//        finally {
//            try {
//                con.close();
//            } catch (SQLException e) {
//                throw new RuntimeException(e);
//            }
//        }
        return list;
    }

    @Override
    public List<PatientInfo> preparedByInfos() {
//        Connection con=DBC.createCp();
        List<PatientInfo> list=new ArrayList<>();
        try(Connection con= DBC.createCp();){
            String query="select EMP_NAME, EMP_NO from   " +
                    " (SELECT (FIRST_NAME || ' ' || MIDDLE_NAME || ' ' || LAST_NAME) EMP_NAME, A.EMP_NO, 2 ordering" +
                    "    FROM HR_EMPLOYEE A, DC_EMPLOYEE_QUALIFICATION B" +
                    "    WHERE     A.EMP_NO = B.EMP_NO" +
                    "    AND UPPER (B.EMP_TYPE) = 'I'" +
                    "    AND UPPER (EMP_LEVEL) IN ('B')  " +
                    "    union  select '--Select One--' EMP_NAME, 'R'  EMP_NO , 1 ordering from dual)" +
                    "order by ordering, EMP_NAME";

            log.info(query);
            Statement st=con.createStatement();
            ResultSet rs=st.executeQuery(query);
            while (rs.next()){
                PatientInfo pi=new PatientInfo();
                pi.setPreparedById(rs.getString(2));
                pi.setPreparedByName(rs.getString(1));
                list.add(pi);
            }
        }catch (Exception e){
            e.printStackTrace();
        }
//        finally {
//            try {
//                con.close();
//            } catch (SQLException e) {
//                throw new RuntimeException(e);
//            }
//        }
        return list;
    }

    @Override
    public List<PatientInfo> finalizedByInfos() {
//        Connection con=DBC.createCp();
        List<PatientInfo> list=new ArrayList<>();
        try (Connection con= DBC.createCp();){
            String query="select EMP_NAME, EMP_NO from   " +
                    " (SELECT (FIRST_NAME || ' ' || MIDDLE_NAME || ' ' || LAST_NAME) EMP_NAME, A.EMP_NO, 2 ordering" +
                    "    FROM HR_EMPLOYEE A, DC_EMPLOYEE_QUALIFICATION B" +
                    "    WHERE     A.EMP_NO = B.EMP_NO" +
                    "    AND UPPER (B.EMP_TYPE) = 'I'" +
                    "    AND UPPER (EMP_LEVEL) IN ('B')  " +
                    "    union  select '--Select One--' EMP_NAME, 'R'  EMP_NO , 1 ordering from dual)" +
                    "order by ordering, EMP_NAME";

            log.info(query);
            Statement st=con.createStatement();
            ResultSet rs=st.executeQuery(query);
            while (rs.next()){
                PatientInfo pi=new PatientInfo();
                pi.setFinalizeById(rs.getString(2));
                pi.setFinalizeByName(rs.getString(1));
                list.add(pi);
            }
        }catch (Exception e){
            e.printStackTrace();
        }
//        finally {
//            try {
//                con.close();
//            } catch (SQLException e) {
//                throw new RuntimeException(e);
//            }
//        }
        return list;
    }

    @Override
    public List<PatientInfo> verifiedByFirstInfos() {
//        Connection con=DBC.createCp();
        List<PatientInfo> list=new ArrayList<>();
        try(Connection con= DBC.createCp();){
            String query="select EMP_NAME, EMP_NO from   " +
                    " (SELECT (FIRST_NAME || ' ' || MIDDLE_NAME || ' ' || LAST_NAME) EMP_NAME, A.EMP_NO, 2 ordering" +
                    "    FROM HR_EMPLOYEE A, DC_EMPLOYEE_QUALIFICATION B" +
                    "    WHERE     A.EMP_NO = B.EMP_NO" +
                    "    AND UPPER (B.EMP_TYPE) = 'I'" +
                    "    AND UPPER (EMP_LEVEL) IN ('B')  " +
                    "    union  select '--Select One--' EMP_NAME, 'R'  EMP_NO , 1 ordering from dual)" +
                    "order by ordering, EMP_NAME";

            log.info(query);
            Statement st= con.createStatement();
            ResultSet rs=st.executeQuery(query);
            while (rs.next()){
                PatientInfo pi=new PatientInfo();
                pi.setVerifiedByFirstId(rs.getString(2));
                pi.setVerifiedByFirstName(rs.getString(1));
                list.add(pi);
            }
        }catch (Exception e){
            e.printStackTrace();
        }
//        finally {
//            try {
//                con.close();
//            } catch (SQLException e) {
//                throw new RuntimeException(e);
//            }
//        }
        return list;
    }

    @Override
    public List<PatientInfo> verifiedBySecondInfos() {
//        Connection con=DBC.createCp();
        List<PatientInfo> list=new ArrayList<>();
        try(Connection con= DBC.createCp();){
            String query="select EMP_NAME, EMP_NO from   " +
                    " (SELECT (FIRST_NAME || ' ' || MIDDLE_NAME || ' ' || LAST_NAME) EMP_NAME, A.EMP_NO, 2 ordering" +
                    "    FROM HR_EMPLOYEE A, DC_EMPLOYEE_QUALIFICATION B" +
                    "    WHERE     A.EMP_NO = B.EMP_NO" +
                    "    AND UPPER (B.EMP_TYPE) = 'I'" +
                    "    AND UPPER (EMP_LEVEL) IN ('B')  " +
                    "    union  select '--Select One--' EMP_NAME, 'R'  EMP_NO , 1 ordering from dual)" +
                    "order by ordering, EMP_NAME";

            log.info(query);
            Statement st=con.createStatement();
            ResultSet rs=st.executeQuery(query);
            while (rs.next()){
                PatientInfo pi=new PatientInfo();
                pi.setVerifiedBySecondName(rs.getString(1));
                pi.setVerifiedBySecondId(rs.getString(2));
                list.add(pi);
            }

        }catch (Exception e){
            e.printStackTrace();
        }
//        finally {
//            try {
//                con.close();
//            } catch (SQLException e) {
//                throw new RuntimeException(e);
//            }
//        }
        return list;
    }

    @Override
    public PatientInfo patientInfo(String accessionNo) {
//        Connection con=DBC.createCp();
        PatientInfo pi=new PatientInfo();
        try(Connection con= DBC.createCp();) {
            String query= "SELECT a.accession_no,c.REG_NO,a.voucher_no,TO_CHAR(TRUNC (TO_DATE (voucher_dt)),'DD/MM/RRRR') VOUCHER_DT,c.full_name patient_name, \n" +
                    "                     cal_age (cal_dob) age, DECODE (c.gender,  'M', 'Male',  'F', 'Female',  'Others') gender, \n" +
                    "                     fnc_testname (a.test_no, 'I') test_name, TO_CHAR(TRUNC (TO_DATE (voucher_dt)),'DD/MM/RRRR') DELIVERY_DT, a.result_entry_timestamp,\n" +
                    "                     (SELECT doctor_name FROM hpms_doctor WHERE doctor_no = a.REFFERED_BY) ref_by_name,fnc_ename (b.verified_by) verified_name, \n" +
                    "                     fnc_ename (b.finalize_by) finalized_name,fnc_ename(b.VERIFY1ST_BY)VERIFY1ST_Name,fnc_ename(b.VERIFY2ND_BY)VERIFY2ND_Name, \n" +
                    "                     FNC_DOCQUALIFICATION_SEAL (b.verified_by) qualification ,\n" +
                    "                     case when admission_no is not null then 'IPD' else 'OPD' end bed ,admission_no \n" +
                    "                     FROM dc_modalityappointment a, dc_imagedynamictestresult b, op_registration c \n" +
                    "                     WHERE     a.accession_no = b.accession_no(+) \n" +
                    "                     AND a.reg_no = c.reg_no \n" +
                    "                   AND a.accession_no ='" + accessionNo + "'";
            log.info("ACCSN : "+accessionNo);

            log.info(query);
            Statement st=con.createStatement();
            ResultSet rs=st.executeQuery(query);
            while (rs.next()){
                pi.setVoucherNo(rs.getString(3));
                pi.setVoucherDate(rs.getString(4));
                pi.setAccessionNo(rs.getString(1));
                pi.setRegNo(rs.getString(2));
                pi.setPatientName(rs.getString(5));
                pi.setAge(rs.getString(6));
                pi.setGender(rs.getString(7));
                pi.setTestName(rs.getString(8));
            }

        }catch (Exception e){
            e.printStackTrace();
        }
//        finally {
//            try {
//                con.close();
//            } catch (SQLException e) {
//                throw new RuntimeException(e);
//            }
//        }
        return pi;
    }

    @Override
    public PatientInfo reportInfo(String accessionNo) {
//        Connection con=DBC.createCp();
        PatientInfo pi=new PatientInfo();
        try(Connection con= DBC.createCp();){
            String query="SELECT c.REG_NO,a.voucher_no,TO_CHAR(TRUNC (TO_DATE (voucher_dt)),'DD/MM/RRRR') VOUCHER_DT,c.full_name patient_name, "
                    + " cal_age (cal_dob) age, DECODE (c.gender,  'M', 'Male',  'F', 'Female',  'Others') gender, "
                    + " fnc_testname (a.test_no, 'I') test_name, TO_CHAR(TRUNC (TO_DATE (voucher_dt)),'DD/MM/RRRR') DELIVERY_DT, a.result_entry_timestamp,"
                    + " (SELECT doctor_name||' '||qualification FROM hpms_doctor WHERE doctor_no = a.REFFERED_BY) ref_by_name,fnc_ename (b.verified_by) verified_name, "
                    + " fnc_ename (b.finalize_by) finalized_name,fnc_ename(b.VERIFY1ST_BY)VERIFY1ST_Name,fnc_ename(b.VERIFY2ND_BY)VERIFY2ND_Name, "
                    + " FNC_DOCQUALIFICATION_SEAL (b.verified_by) qualification ,"
                    + " case when admission_no is not null then 'IPD' else 'OPD' end bed ,admission_no "
                    + " FROM dc_modalityappointment a, dc_imagedynamictestresult b, op_registration c "
                    + " WHERE     a.accession_no = b.accession_no(+) "
                    + " AND a.reg_no = c.reg_no "
                    + " AND a.accession_no ='" + accessionNo + "'";

            log.info(query);
            Statement st=con.createStatement();
            ResultSet rs=st.executeQuery(query);
            while (rs.next()){
                pi.setRegNo(rs.getString(1) == null ? "" : rs.getString(1));
                pi.setVoucherNo(rs.getString(2) == null ? "" : rs.getString(2));
                pi.setVoucherDate(rs.getString(3));
                pi.setDeliveryDate(rs.getString(8));
                pi.setPatientName(rs.getString(4) == null ? "" : rs.getString(4));
                pi.setAge(rs.getString(5) == null ? "" : rs.getString(5));
                pi.setGender(rs.getString(6) == null ? "" : rs.getString(6));
                pi.setTestName(rs.getString(7) == null ? "" : rs.getString(7));
                pi.setRefDoctor(rs.getString(10) == null ? "" : rs.getString(10));
                pi.setPreparedByName(rs.getString(11) == null ? "" : rs.getString(11));
                pi.setFinalizeByName(rs.getString(12) == null ? "" : rs.getString(12));
                pi.setVerifiedByFirstName(rs.getString(13)==null? "":rs.getString(13));
                pi.setVerifiedBySecondName(rs.getString(14)==null? "":rs.getString(14));
                pi.setBed(rs.getString(16) == null ? "" : rs.getString(16));
                pi.setQualification(rs.getString(15) == null ? "" : rs.getString(15));
                pi.setAdmissionNo(rs.getString(17) == null ? "" : rs.getString(17));
            }
        }catch (Exception e){
            e.printStackTrace();
        }
//        finally {
//            try {
//                con.close();
//            } catch (SQLException e) {
//                throw new RuntimeException(e);
//            }
//        }
        return pi;
    }

    @Override
    public List<PatientInfo> finalizedByInfos1(String accessionNo) {
//        Connection con=DBC.createCp();
        List<PatientInfo> list=new ArrayList<>();
        try(Connection con= DBC.createCp();){
            String query="select DOCTOR_NO,DOCTOR_NAME,QUALIFICATION" +
                    "    from (select EMP_NO DOCTOR_NO, ACCESSION_NO, q.EMP_NAME DOCTOR_NAME, q.EMP_QUALIFICATION QUALIFICATION, 1 sl_no" +
                    "    from dc_imagedynamictestresult i, dc_employee_qualification q" +
                    "    where i.VERIFIED_BY = q.EMP_NO" +
                    "    and EMP_TYPE = 'I'" +
                    "    union all" +
                    "    select EMP_NO DOCTOR_NO, ACCESSION_NO, q.EMP_NAME DOCTOR_NAME, q.EMP_QUALIFICATION QUALIFICATION, 1 sl_no" +
                    "    from dc_imagedynamictestresult i, dc_employee_qualification q" +
                    "    where i.FINALIZE_BY = q.EMP_NO" +
                    "    and EMP_TYPE = 'I'" +
                    "    union all" +
                    "    select EMP_NO DOCTOR_NO, ACCESSION_NO, q.EMP_NAME DOCTOR_NAME, q.EMP_QUALIFICATION QUALIFICATION, 1 sl_no" +
                    "    from dc_imagedynamictestresult i, dc_employee_qualification q" +
                    "    where i.VERIFY1ST_BY = q.EMP_NO" +
                    "    and EMP_TYPE = 'I'" +
                    "    union all" +
                    "    select EMP_NO DOCTOR_NO, ACCESSION_NO, q.EMP_NAME DOCTOR_NAME, q.EMP_QUALIFICATION QUALIFICATION, 1 sl_no" +
                    "    from dc_imagedynamictestresult i, dc_employee_qualification q" +
                    "    where i.VERIFY2ND_BY = q.EMP_NO" +
                    "     and EMP_TYPE = 'I')" +
                    "where DOCTOR_NAME is not null and ACCESSION_NO ='" + accessionNo + "'";

            log.info(query);
            Statement st=con.createStatement();
            ResultSet rs=st.executeQuery(query);
            while (rs.next()){
                PatientInfo pi=new PatientInfo();
                pi.setFinalizeById(rs.getString(1));
                pi.setFinalizeByName(rs.getString(2));

                list.add(pi);
            }
        }catch (SQLException e){
            e.printStackTrace();
        }
//        finally {
//            try {
//                con.close();
//            } catch (SQLException e) {
//                throw new RuntimeException(e);
//            }
//        }
        return list;
    }

    @Override
    public List<PatientInfo> completePatientInfos() {
//        Connection con=DBC.createCp();
        List<PatientInfo> list=new ArrayList<>();
        try(Connection con= DBC.createCp();){
            String query="SELECT PRIORITY, VOUCHER_NO,ACCESSION_NO, DELIVERY_DT, REG_NO,PATIENTNAME, ADMISSION_NO, TEST_NO, VOUCHER_DT, TEST_NAME,SC_DT,  RESULT_CHECK " +
                    "         FROM ( " +
                    "SELECT A.PRIORITY, " +
                    "       A.VOUCHER_NO, " +
                    "       A.ACCESSION_NO, " +
                    "       A.DELIVERY_DT, " +
                    "       REG_NO, " +
                    "      NVL( FNC_PATIENTNAME (REG_NO),'N/A') PATIENTNAME, " +
                    "       ADMISSION_NO, " +
                    "       A.TEST_NO, " +
                    "       (SELECT TO_CHAR (VOUCHER_DT, 'RRRR-MM-DD') FROM FN_VOUCHERMST WHERE VOUCHER_NO = A.VOUCHER_NO)  VOUCHER_DT, " +
                    "       FNC_ITEMNAME (A.TEST_NO) TEST_NAME, " +
                    "       SC_DT, " +
                    "       (SELECT COUNT (1) " +
                    "          FROM DC_IMAGEDYNAMICTESTRESULT " +
                    "         WHERE ACCESSION_NO = A.ACCESSION_NO AND FINAL_FLAG = 'Y')     RESULT_CHECK " +
                    "  FROM DC_MODALITYAPPOINTMENT A " +
                    " WHERE A.ACCESSION_NO IS NOT NULL AND  TO_CHAR(VOUCHER_DT, 'RRRR-MM-DD') = TO_CHAR (SYSDATE,'RRRR-MM-DD'))" +
                    " WHERE RESULT_CHECK=1 " +
                    "  ORDER BY VOUCHER_DT DESC, VOUCHER_NO ASC  ";

            log.info(query);
            Statement st=con.createStatement();
            ResultSet rs=st.executeQuery(query);
            while (rs.next()){
                PatientInfo patientInfo = new PatientInfo();
                patientInfo.setVoucherDate(rs.getString("VOUCHER_DT"));
                patientInfo.setVoucherNo(rs.getString("voucher_no"));
                patientInfo.setAccessionNo(rs.getString("accession_no"));
                patientInfo.setTestName(rs.getString("test_name"));
                patientInfo.setRegNo(rs.getString("reg_no"));
                patientInfo.setPatientName(rs.getString("patientname"));
                patientInfo.setYesCheck("Yes");
                list.add(patientInfo);
            }

        }catch (Exception e){
            e.printStackTrace();
        }
//        finally {
//            try {
//                con.close();
//            } catch (SQLException e) {
//                throw new RuntimeException(e);
//            }
//        }
        return list;
    }

    @Override
    public PatientInfo completeSetPatientInfo(String employeeId, String accessionNo) {
//        Connection con=DBC.createCp();
        PatientInfo pi=new PatientInfo();
        try(Connection con= DBC.createCp();){
            String query="SELECT a.priority,b.test_done, a.accession_no,a.admission_no,to_char(voucher_dt,'dd/MM/yyyy hh12:mm') voucher_dt,b.FINALIZE_BY,b.VERIFIED_BY,"
                    + "b.VERIFY1ST_BY, b.VERIFY2ND_BY, a.voucher_no,a.reg_no, c.full_name patient_name,cal_age (cal_dob) age,"
                    + " DECODE (c.gender,  'M', 'Male',  'F', 'Female',  'Others') gender,"
                    + " a.test_no, fnc_testname (a.test_no, 'I') test_name, a.delivery_dt,"
                    + " b.result_status, a.result_entry_timestamp, FNC_CLIENTNAME (a.reg_no) sponsor,"
                    + " (SELECT doctor_name||' '||qualification  FROM hpms_doctor WHERE doctor_no = a.REFFERED_BY) ref_by_name,"
                    + " DECODE (b.result_status, 0, '', (SELECT level_name FROM dc_verifylevel x "
                    + " WHERE level_no = b.result_status)) rs_level,"
                    + " (select LOGEMP_NO FROM HR_EMPLOYEE WHERE EMP_NO='" + employeeId + "')logEmpNo "
                    + " FROM dc_modalityappointment a,dc_imagedynamictestresult b, op_registration c "
                    + " WHERE     a.accession_no = b.accession_no(+) "
                    + " AND a.reg_no = c.reg_no "
                    + " AND a.accession_no = '" + accessionNo + "'";

            Statement st=con.createStatement();
            ResultSet rs=st.executeQuery(query);
            while (rs.next()){


                pi.setAccessionNo(rs.getString(3));
                pi.setAdmissionNo(rs.getString(4));
                pi.setVoucherDate(rs.getString(5));
                pi.setFinalizeBy(rs.getString(6));
                pi.setVerifiedBy(rs.getString(7));
                pi.setVerifiedByFirstName(rs.getString(8));
                pi.setVerifiedBySecondName(rs.getString(9));
                pi.setVoucherNo(rs.getString(10));
                pi.setRegNo(rs.getString(11));
                pi.setPatientName(rs.getString(12));
                pi.setAge(rs.getString(13));
                pi.setGender(rs.getString(14));
                pi.setTestNo(rs.getString(15));
                pi.setTestName(rs.getString(16));
                pi.setRefDoctor(rs.getString(21));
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
        return pi;
    }

    @Override
    public PatientInfo pendingSetPatientInfo(String employeeId, String accessionNo) {
//        Connection con=DBC.createCp();
        PatientInfo pi=new PatientInfo();
        try (Connection con= DBC.createCp();){

            String query="SELECT a.priority,b.test_done, a.accession_no,a.admission_no,to_char(voucher_dt,'dd/MM/yyyy hh12:mm') voucher_dt,b.FINALIZE_BY,b.VERIFIED_BY,"
                    + "b.VERIFY1ST_BY, b.VERIFY2ND_BY, a.voucher_no,a.reg_no, c.full_name patient_name,cal_age (cal_dob) age,"
                    + " DECODE (c.gender,  'M', 'Male',  'F', 'Female',  'Others') gender,"
                    + " a.test_no, fnc_testname (a.test_no, 'I') test_name, a.delivery_dt,"
                    + " b.result_status, a.result_entry_timestamp, FNC_CLIENTNAME (a.reg_no) sponsor,"
                    + " (SELECT doctor_name||' '||qualification  FROM hpms_doctor WHERE doctor_no = a.REFFERED_BY) ref_by_name,"
                    + " DECODE (b.result_status, 0, '', (SELECT level_name FROM dc_verifylevel x "
                    + " WHERE level_no = b.result_status)) rs_level,"
                    + " (select LOGEMP_NO FROM HR_EMPLOYEE WHERE EMP_NO='" + employeeId + "')logEmpNo "
                    + " FROM dc_modalityappointment a,dc_imagedynamictestresult b, op_registration c "
                    + " WHERE     a.accession_no = b.accession_no(+) "
                    + " AND a.reg_no = c.reg_no "
                    + " AND a.accession_no = '" + accessionNo + "'";

            Statement st=con.createStatement();
            ResultSet rs=st.executeQuery(query);
            while(rs.next()){
                pi.setAccessionNo(rs.getString(3));
                pi.setAdmissionNo(rs.getString(4));
                pi.setVoucherDate(rs.getString(5));
                pi.setFinalizeBy(rs.getString(6));
                pi.setVerifiedBy(rs.getString(7));
                pi.setVerifiedByFirstName(rs.getString(8));
                pi.setVerifiedBySecondName(rs.getString(9));
                pi.setVoucherNo(rs.getString(10));
                pi.setRegNo(rs.getString(11));
                pi.setPatientName(rs.getString(12));
                pi.setAge(rs.getString(13));
                pi.setGender(rs.getString(14));
                pi.setTestNo(rs.getString(15));
                pi.setTestName(rs.getString(16));
                pi.setRefDoctor(rs.getString(21));
            }

        }catch (Exception e){
            e.printStackTrace();
        }
//        finally {
//            try {
//                con.close();
//            } catch (SQLException e) {
//                throw new RuntimeException(e);
//            }
//        }
        return pi;
    }

    @Override
    public String getPath() {
//        Connection con=DBC.createCp();
        String path="";
        try(Connection con= DBC.createCp();){
            String query="select PACS_IMAGE_PATH FROM SC_SYSTEM_CONTROL WHERE  COMPANY_NO='1'";
            Statement st=con.createStatement();
            ResultSet rs=st.executeQuery(query);
            while (rs.next()){
                path = rs.getString("PACS_IMAGE_PATH");
            }
            log.info("Image path : "+path);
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
        return path;
    }

    @Override
    public void  saveOrUpdateInfo(String employeeId, String accessionNo, String voucherNo, String testNo, String testName, String preBy, String fyBy, String vFirstBy, String vSecondBy, String pendingPadb) {
        int getRecord = 0;
        PreparedStatement pstm=null;
//        Connection con=DBC.createCp();
        try (Connection con= DBC.createCp()){
            String getQuery = "select * from dc_imagedynamictestresult "
                    + " where accession_no='" + accessionNo + "'";
            pstm = con.prepareStatement(getQuery);
            log.info("getQuery" + getQuery);
            ResultSet getRs = pstm.executeQuery();
            while (getRs.next()) {
                getRecord += 1;
            }
            log.info("getRecord : " + getRecord);
            java.util.Date date = new java.util.Date();
            if (getRecord == 0) {

                String insertQuery = "insert into dc_imagedynamictestresult(accession_no,voucher_no,report_header, finalize_by,finalize_timestamp,"
                        + " final_flag,verified_by,test_no,reported_by,report_time ,test_done,verified_timestamp,verify_flag,company_no,VERIFY1ST_BY,VERIFY1ST_TIMESTAMP,VERIFY2ND_BY,VERIFY2ND_TIMESTAMP,PAD_FLAG)"
                        + " values(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
                log.info("insertQuery :" + insertQuery);
                pstm = con.prepareStatement(insertQuery);
                pstm.setString(1, accessionNo);
                pstm.setString(2, voucherNo);
                pstm.setString(3, testName);
                pstm.setString(4, fyBy);
                pstm.setTimestamp(5, new Timestamp(date.getTime()));
                pstm.setString(6, "Y");
                pstm.setString(7, preBy);
                pstm.setString(8, testNo);
                pstm.setString(9, employeeId);
                pstm.setDate(10, new java.sql.Date(date.getTime()));
                pstm.setString(11, "Y");
                pstm.setTimestamp(12, new Timestamp(date.getTime()));
                pstm.setString(13, "Y");
                pstm.setString(14, "1");
                pstm.setString(15, vFirstBy);
                pstm.setTimestamp(16,new Timestamp(date.getTime()));
                pstm.setString(17, vSecondBy);
                pstm.setTimestamp(18,new Timestamp(date.getTime()));
                if(pendingPadb.equals("1")){
                    pstm.setString(19, "Y");
                }else{
                    pstm.setString(19, "N");
                }
                pstm.executeUpdate();

                //Update DC_MODALITYAPPOINTMENT table
                String updQry = "update dc_modalityappointment set  result_entry_by=?,result_entry_flag=?,"
                        + " result_entry_timestamp=?,result_finalize_by=?, result_finalize_timestamp=?,"
                        + " result_finalize_flag=?  where accession_no=?";
                pstm = con.prepareStatement(updQry);
                log.info("updQry : " + updQry);
                pstm.setString(1, employeeId);
                pstm.setString(2, "Y");
                pstm.setTimestamp(3, new Timestamp(date.getTime()));
                pstm.setString(4, fyBy);
                pstm.setTimestamp(5, new Timestamp(date.getTime()));
                pstm.setString(6, "Y");
                pstm.setString(7, accessionNo);
                pstm.executeUpdate();
                ///

                String queryUP = "update hr_employee set LOGEMP_NO = ?  where EMP_NO=?";
                log.info("queryUP" + queryUP);
                pstm = con.prepareStatement(queryUP);
                pstm.setString(1, preBy);
                pstm.setString(2, employeeId);
                pstm.executeUpdate();
//                preparedBy.setDisable(true);
//                finalizedBy.setDisable(true);
//                verifiedByFirst.setDisable(true);
//                verifiedBySecond.setDisable(true);

                log.info("Insert Table :"+insertQuery);
            } else {
                String resultQuery = "update dc_imagedynamictestresult set  finalize_by=?,finalize_timestamp=?,"
                        + " final_flag=?,verified_by=?, verified_timestamp=?, verify_flag=?,VERIFY1ST_BY=?,VERIFY1ST_TIMESTAMP=?,VERIFY2ND_BY=?,VERIFY2ND_TIMESTAMP=?  where accession_no=?";
                pstm = con.prepareStatement(resultQuery);
                log.info("resultQuery" + resultQuery);
                pstm.setString(1, fyBy);
                pstm.setTimestamp(2, new Timestamp(date.getTime()));
                pstm.setString(3, "Y");
                pstm.setString(4, preBy);
                pstm.setTimestamp(5, new Timestamp(date.getTime()));
                pstm.setString(6, "Y");
                pstm.setString(7, vFirstBy);
                pstm.setTimestamp(8, new Timestamp(date.getTime()));
                pstm.setString(9, vSecondBy);
                pstm.setTimestamp(10, new Timestamp(date.getTime()));
                pstm.setString(11, accessionNo);
                pstm.executeUpdate();
                log.info("Update Table :"+resultQuery);
                //Update DC_MODALITYAPPOINTMENT table
                String updQry = "update dc_modalityappointment set  result_entry_by=?,result_entry_flag=?,"
                        + " result_entry_timestamp=?,result_finalize_by=?, result_finalize_timestamp=?,"
                        + " result_finalize_flag=?  where accession_no=?";
                pstm = con.prepareStatement(updQry);
                log.info("updQry" + updQry);
                pstm.setString(1, employeeId);
                pstm.setString(2, "Y");
                pstm.setTimestamp(3, new Timestamp(date.getTime()));
                pstm.setString(4, fyBy);
                pstm.setTimestamp(5, new Timestamp(date.getTime()));
                pstm.setString(6, "Y");
                pstm.setString(7, accessionNo);
                pstm.executeUpdate();
                ///

                String queryUP = "update hr_employee set LOGEMP_NO = ?  where EMP_NO=?";
                pstm = con.prepareStatement(queryUP);
                log.info("queryUP" + queryUP);
                pstm.setString(1, preBy);
                pstm.setString(2, employeeId);
                pstm.executeUpdate();
//                preparedBy.setDisable(true);
//                finalizedBy.setDisable(true);
//                verifiedByFirst.setDisable(true);
//                verifiedBySecond.setDisable(true);

            }

        }catch (SQLException ex) {
            log.info ("SQLException:" + ex.getMessage());

        }
//        finally {
//            try {
//                con.close();
//            } catch (SQLException e) {
//                throw new RuntimeException(e);
//            }
//        }
    }

    @Override
    public void completeSaveOrUpdateInfo(String employeeId, String accessionNo, String voucherNo, String testNo, String testName, String preBy, String fyBy, String vFirstBy, String vSecondBy,String pendingPadb) {
        int getRecord = 0;
        PreparedStatement pstm = null;
//        Connection con=DBC.createCp();
        try(Connection con= DBC.createCp();) {
            String getQuery = "select * from dc_imagedynamictestresult "
                    + " where accession_no='" + accessionNo + "'";
            pstm =con.prepareStatement(getQuery);
            log.info("getQuery" + getQuery);
            ResultSet getRs = pstm.executeQuery();
            while (getRs.next()) {
                getRecord += 1;
            }
            log.info("getRecord" + getRecord);
            java.util.Date date = new java.util.Date();
            if (getRecord == 0) {

                String insertQuery = "insert into dc_imagedynamictestresult(accession_no,voucher_no,report_header, finalize_by,finalize_timestamp,"
                        + " final_flag,verified_by,test_no,reported_by,report_time ,test_done,verified_timestamp,verify_flag,company_no,VERIFY1ST_BY,VERIFY1ST_TIMESTAMP,VERIFY2ND_BY,VERIFY2ND_TIMESTAMP,PAD_FLAG)"
                        + " values(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
                log.info("insertQuery" + insertQuery);
                pstm = con.prepareStatement(insertQuery);
                pstm.setString(1, accessionNo);
                pstm.setString(2, voucherNo);
                pstm.setString(3, testName);
                pstm.setString(4, fyBy);
                pstm.setTimestamp(5, new Timestamp(date.getTime()));
                pstm.setString(6, "Y");
                pstm.setString(7, preBy);
                pstm.setString(8, testNo);
                pstm.setString(9, employeeId);
                pstm.setDate(10, new java.sql.Date(date.getTime()));
                pstm.setString(11, "Y");
                pstm.setTimestamp(12, new Timestamp(date.getTime()));
                pstm.setString(13, "Y");
                pstm.setString(14, "1");
                pstm.setString(15, vFirstBy);
                pstm.setTimestamp(16,new Timestamp(date.getTime()));
                pstm.setString(17, vSecondBy);
                pstm.setTimestamp(18,new Timestamp(date.getTime()));

                if(pendingPadb.equals("1")){
                    pstm.setString(19, "Y");
                }else{
                    pstm.setString(19, "N");
                }
                pstm.executeUpdate();

                //Update DC_MODALITYAPPOINTMENT table
                String updQry = "update dc_modalityappointment set  result_entry_by=?,result_entry_flag=?,"
                        + " result_entry_timestamp=?,result_finalize_by=?, result_finalize_timestamp=?,"
                        + " result_finalize_flag=?  where accession_no=?";
                pstm =con.prepareStatement(updQry);
                log.info("updQry : "+updQry);
                pstm.setString(1, employeeId);
                pstm.setString(2, "Y");
                pstm.setTimestamp(3, new Timestamp(date.getTime()));
                pstm.setString(4, fyBy);
                pstm.setTimestamp(5, new Timestamp(date.getTime()));
                pstm.setString(6, "Y");
                pstm.setString(7, accessionNo);
                pstm.executeUpdate();
                ///

                String queryUP = "update hr_employee set LOGEMP_NO = ?  where EMP_NO=?";
                log.info("queryUP : "+queryUP);
                pstm = con.prepareStatement(queryUP);
                pstm.setString(1, preBy);
                pstm.setString(2, employeeId);
                pstm.executeUpdate();
//                preparedBy.setDisable(true);
//                finalizedBy.setDisable(true);
//                verifiedByFirst.setDisable(true);
//                verifiedBySecond.setDisable(true);

                log.info("Insert Table :"+insertQuery);
            } else {
                String resultQuery = "update dc_imagedynamictestresult set  finalize_by=?,finalize_timestamp=?,"
                        + " final_flag=?,verified_by=?, verified_timestamp=?, verify_flag=?,VERIFY1ST_BY=?,VERIFY1ST_TIMESTAMP=?,VERIFY2ND_BY=?,VERIFY2ND_TIMESTAMP=?  where accession_no=?";
                pstm = con.prepareStatement(resultQuery);
                log.info("resultQuery : "+resultQuery);
                pstm.setString(1, fyBy);
                pstm.setTimestamp(2, new Timestamp(date.getTime()));
                pstm.setString(3, "Y");
                pstm.setString(4, preBy);
                pstm.setTimestamp(5, new Timestamp(date.getTime()));
                pstm.setString(6, "Y");
                pstm.setString(7, vFirstBy);
                pstm.setTimestamp(8, new Timestamp(date.getTime()));
                pstm.setString(9, vSecondBy);
                pstm.setTimestamp(10, new Timestamp(date.getTime()));
                pstm.setString(11, accessionNo);
                pstm.executeUpdate();
                log.info("Update Table :"+resultQuery);
                //Update DC_MODALITYAPPOINTMENT table
                String updQry = "update dc_modalityappointment set  result_entry_by=?,result_entry_flag=?,"
                        + " result_entry_timestamp=?,result_finalize_by=?, result_finalize_timestamp=?,"
                        + " result_finalize_flag=?  where accession_no=?";
                pstm = con.prepareStatement(updQry);
                log.info("updQry : "+updQry);
                pstm.setString(1, employeeId);
                pstm.setString(2, "Y");
                pstm.setTimestamp(3, new Timestamp(date.getTime()));
                pstm.setString(4, fyBy);
                pstm.setTimestamp(5, new Timestamp(date.getTime()));
                pstm.setString(6, "Y");
                pstm.setString(7, accessionNo);
                pstm.executeUpdate();
                ///

                String queryUP = "update hr_employee set LOGEMP_NO = ?  where EMP_NO=?";
                pstm = con.prepareStatement(queryUP);
                pstm.setString(1, preBy);
                pstm.setString(2, employeeId);
                pstm.executeUpdate();
//                preparedBy.setDisable(true);
//                finalizedBy.setDisable(true);
//                verifiedByFirst.setDisable(true);
//                verifiedBySecond.setDisable(true);

            }
        }
        catch (SQLException ex) {
            log.info("SQLException:" + ex.getMessage());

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
