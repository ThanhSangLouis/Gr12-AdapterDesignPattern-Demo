public class Application {
    public static void main(String[] args) {
        XmlData xmlData = new XmlData();
        JsonAnalysisService service = new JsonAnalysisService();

        DataProcessor adapter = new XmlToJsonAdapter(service);

        String data = xmlData.getXMLData();

        adapter.processData(data);
    }
}
