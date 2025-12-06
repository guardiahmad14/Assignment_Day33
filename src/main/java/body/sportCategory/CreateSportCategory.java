package body.sportCategory;

import org.json.JSONObject;

public class CreateSportCategory {

    public JSONObject getBodyCreateSportCategory(String name) {
        JSONObject body = new JSONObject();
        body.put("name", name);
        return body;
    }
}
