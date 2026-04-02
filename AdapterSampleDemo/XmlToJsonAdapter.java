public class XmlToJsonAdapter implements DataProcessor {
    private final JsonAnalysisService adaptee;
    public XmlToJsonAdapter(JsonAnalysisService adaptee)
    {
        this.adaptee = adaptee;
    }
    private String getValue(String Data, String tag)
    {
        return Data.split("<" + tag + ">")[1].split("</" + tag + ">")[0];
    }
    private String convertXmlToJson(String Data)
    {
        String name = getValue(Data, "name");
        String price = getValue(Data, "price");
        return "{\"name\":\"" + name + "\",\"price\":" + price + "}";
    }
    public void processData(String Data)
    {
        String jsonData = convertXmlToJson(Data);
        adaptee.processJson(jsonData);
    }

}
