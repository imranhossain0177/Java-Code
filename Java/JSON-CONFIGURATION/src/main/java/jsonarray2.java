public static JSONObject searchJSONArray(String searchId) throws IOException, ParseException {
    String filePath="./src/main/resources/students.json";
    JSONParser parser=new JSONParser();
    JSONArray jsonArray= (JSONArray) parser.parse(new FileReader(filePath));

    for(Object obj: jsonArray){
        JSONObject jsonObject= (JSONObject) obj;
        String id= (String) jsonObject.get("id");
        if(id.equals(searchId)){
            return jsonObject;
        }
    }
    return return new JSONObject();
    ;
}