package io.openliberty.guides.bloomberg.view;

import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Named;
import jakarta.annotation.PostConstruct;
import org.primefaces.model.charts.ChartData;
import org.primefaces.model.charts.line.LineChartDataSet;
import org.primefaces.model.charts.line.LineChartModel;
import java.util.List;

@Named
@RequestScoped
public class StockBean {
    private LineChartModel lineModel;

    @PostConstruct
    public void init() {
        lineModel = new LineChartModel();
        ChartData data = new ChartData();
        LineChartDataSet dataSet = new LineChartDataSet();
        
        // Linking API History to Live Rising Quote
        List<Object> values = List.of(178.50, 180.00, 248.10, 252.20, 255.92);
        dataSet.setData(values);
        dataSet.setLabel("AAPL Rising Quote");
        dataSet.setBorderColor("#00ff41"); // Bloomberg Green
        dataSet.setTension(0.2);
        
        data.addChartDataSet(dataSet);
        data.setLabels(List.of("Mar 31", "Apr 01", "12:00", "14:00", "16:00"));
        lineModel.setData(data);
    }
    public LineChartModel getLineModel() { return lineModel; }
}
