package com.automation.dataproviders;

import com.automation.models.CheckoutData;
import com.automation.utils.JsonDataReader;
import org.testng.annotations.DataProvider;

import java.util.List;

public class CheckoutDataProvider {

    @DataProvider(name = "checkoutData")
    public static Object[][] checkoutData() throws Exception {
        List<CheckoutData> rows = JsonDataReader.read("testdata/checkout.json", CheckoutData[].class);
        Object[][] data = new Object[rows.size()][1];
        for (int i = 0; i < rows.size(); i++) {
            data[i][0] = rows.get(i);
        }
        return data;
    }
}
