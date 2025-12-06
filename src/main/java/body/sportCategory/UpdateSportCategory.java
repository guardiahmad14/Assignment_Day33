package body.sportCategory;

import org.json.JSONObject;

public class UpdateSportCategory {

    public JSONObject UpdateSportCategory(String name) {
        JSONObject body = new JSONObject();
        body.put("name", name);
        return body;
    }
}
