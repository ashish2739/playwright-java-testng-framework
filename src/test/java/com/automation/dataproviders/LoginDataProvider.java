package com.automation.dataproviders;

import com.automation.models.LoginData;
import com.automation.utils.ExcelReader;
import com.automation.utils.JsonDataReader;
import org.testng.annotations.DataProvider;

import java.util.List;

public class LoginDataProvider {

    @DataProvider(name = "loginData")
    public static Object[][] loginData() throws Exception {
        List<LoginData> rows = JsonDataReader.read("testdata/login.json", LoginData[].class);
        Object[][] data = new Object[rows.size()][1];
        for (int i = 0; i < rows.size(); i++) {
            data[i][0] = rows.get(i);
        }
        return data;
    }

    @DataProvider(name = "loginDataExcel")
    public static Object[][] loginDataExcel() throws Exception {
        List<String[]> rows = ExcelReader.read("testdata/login.xlsx", "Login");
        Object[][] data = new Object[rows.size()][1];
        for (int i = 0; i < rows.size(); i++) {
            String[] r = rows.get(i);
            LoginData d = new LoginData();
            d.setDescription(r[0]);
            d.setUsername(r[1]);
            d.setPassword(r[2]);
            d.setExpectedSuccess(Boolean.parseBoolean(r[3]));
            d.setExpectedError(r[4]);
            data[i][0] = d;
        }
        return data;
    }
}
