package org.example.practice2;
import java.net.*;
import java.io.*;
import org.json.*;
public class httpClient {
    public static void main(String[] args) throws Exception {
        String qCode = "DqJmPok8";
        String studentCode = "B22DCCN301";

        String baseURL = "http://36.50.135.242:2230/api/rest/data";;
        String getURL = baseURL + "?studentCode=" + studentCode + "&qCode=" + qCode;

        try {
            URL url = new URL(getURL);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");
            BufferedReader br = new BufferedReader(new InputStreamReader(conn.getInputStream()));
            String line;
            StringBuilder sb = new StringBuilder();
            while ((line = br.readLine()) != null) {
                sb.append(line);
            }
            br.close();
            JSONObject jsonObject = new JSONObject(sb.toString());
            String requestId = jsonObject.getString("requestId");
            JSONArray data = jsonObject.getJSONArray("data");
            int sum = 0;
            for (int i = 0; i < data.length(); i++) {
                sum += data.getInt(i);
            }
            JSONObject requestData = new JSONObject();
            requestData.put("studentCode", studentCode);
            requestData.put("qCode", qCode);
            requestData.put("requestId", requestId);
            requestData.put("answer", sum);

            URL postURL = new URL(baseURL + "/submit");
            HttpURLConnection postConn = (HttpURLConnection) postURL.openConnection();
            postConn.setDoOutput(true);
            postConn.setRequestMethod("POST");
            postConn.setRequestProperty("Content-Type", "application/json");
            OutputStream os = postConn.getOutputStream();
            os.write(requestData.toString().getBytes());

            br = new BufferedReader(new InputStreamReader(postConn.getInputStream()));
            sb = new StringBuilder();
            while ((line = br.readLine()) != null) {
                sb.append(line);
            }
            System.out.println(sb.toString());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
