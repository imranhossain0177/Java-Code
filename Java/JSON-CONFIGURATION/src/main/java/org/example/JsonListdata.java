public static void updateJSONList(int index, String key, String value) throws IOException, ParseException {
    String fileName="./src/main/resources/student.json";
    JSONParser jsonParser = new JSONParser();
    Object obj = jsonParser.parse(new FileReader(fileName));
    JSONArray jsonArray = (JSONArray) obj;

    JSONObject jsonObject = (JSONObject) jsonArray.get(index);
    jsonObject.put(key, value);

    FileWriter file = new FileWriter(fileName);
    file.write(jsonArray.toJSONString());
    file.flush();
    file.close();
    System.out.println("Updated!");
    System.out.print(jsonArray); }