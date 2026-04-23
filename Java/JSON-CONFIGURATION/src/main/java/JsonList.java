public static void main(String[] args) throws IOException, ParseException {    String fileName = "./src/main/resources/users.json";
    JSONParser jsonParser = new JSONParser();
    JSONArray empArray = (JSONArray) jsonParser.parse(new FileReader(fileName));


    JSONObject jsonObject = new JSONObject();
    jsonObject.put("id", id);
    jsonObject.put("name", name);
    jsonObject.put("designation", des);
    jsonObject.put("address", address);

    empArray.add(jsonObject);

    FileWriter fw = new FileWriter(fileName);
    fw.write(empArray.toJSONString());
    fw.flush();
    fw.close();
  }