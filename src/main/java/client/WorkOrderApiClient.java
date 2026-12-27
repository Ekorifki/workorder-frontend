package client;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import model.WorkOrder;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.ArrayList;
import java.util.List;

public class WorkOrderApiClient {
    private static final String BASE_URL = "http://localhost:8080/api/work-orders";
    private final HttpClient httpClient;
    private final ObjectMapper objectMapper;

    public WorkOrderApiClient() {
        this.httpClient = HttpClient.newHttpClient();
        this.objectMapper = new ObjectMapper();
    }

    public List<WorkOrder> getAllWorkOrders() {
        try {
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(BASE_URL))
                    .GET()
                    .build();

            HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
            if (response.statusCode() == 200) {
                return objectMapper.readValue(response.body(), new TypeReference<List<WorkOrder>>() {});
            }
        } catch (Exception e) {
            System.out.println("Error API GET: " + e.getMessage());
        }
        return new ArrayList<>();
    }

    public boolean tambahData(WorkOrder wo) {
        try {
            String json = objectMapper.writeValueAsString(wo);
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(BASE_URL))
                    .header("Content-Type", "application/json")
                    .POST(HttpRequest.BodyPublishers.ofString(json))
                    .build();

            HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
            return response.statusCode() == 200 || response.statusCode() == 201;
        } catch (Exception e) {
            System.out.println("Error API POST: " + e.getMessage());
            return false;
        }
    }

    public boolean ubahData(WorkOrder wo) {
        try {
            String json = objectMapper.writeValueAsString(wo);
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(BASE_URL + "/" + wo.getIdWorkOrder()))
                    .header("Content-Type", "application/json")
                    .PUT(HttpRequest.BodyPublishers.ofString(json))
                    .build();

            HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
            return response.statusCode() == 200;
        } catch (Exception e) {
            System.out.println("Error API PUT: " + e.getMessage());
            return false;
        }
    }

    public boolean hapusData(String idWorkOrder) {
        try {
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(BASE_URL + "/" + idWorkOrder))
                    .DELETE()
                    .build();

            HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
            return response.statusCode() == 200 || response.statusCode() == 204;
        } catch (Exception e) {
            System.out.println("Error API DELETE: " + e.getMessage());
            return false;
        }
    }
}
