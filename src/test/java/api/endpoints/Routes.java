package api.endpoints;

public class Routes {
	public static String base_url = "https://restful-booker.herokuapp.com";
	public static String get_url = base_url+"/booking";
	public static String post_url = base_url+"/booking";
	public static String update_url = base_url+"/booking/{userId}";
	public static String patch_url = base_url+"/booking/{userId}";
	public static String delete_url = base_url+"/booking/{userId}";
	public static String auth_url = base_url+"/auth";
}