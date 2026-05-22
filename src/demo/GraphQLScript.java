package demo;

import static io.restassured.RestAssured.*;

import org.testng.Assert;

import io.restassured.path.json.JsonPath;


public class GraphQLScript {
	
	public static void main(String[] args) {
		
		
		//Query
		
		int characterId=23095;
		String response= given().log().all()
		.header("Content-Type","application/json")
		.body("{\"query\":\"query($characterId : Int!, $episodeId : Int!)\\n{\\n    character(characterId:$characterId) {\\n        name\\n        gender\\n        status\\n        id\\n    }\\n    location(locationId: 8) {\\n        name\\n        dimension\\n    }\\n    episode(episodeId: $episodeId) {\\n        name\\n        air_date\\n        episode\\n    }\\n    characters(filters: {name: \\\"Rahul\\\"}) {\\n        info {\\n            count\\n        }\\n        result {\\n            name\\n            type\\n        }\\n    }\\n    episodes(filters: {episode: \\\"hulu\\\"}) {\\n        result {\\n            id\\n            name\\n            air_date\\n            episode\\n        }\\n    }\\n}\",\"variables\":{\"characterId\":"+characterId+",\"episodeId\":1}}")
		.when().post("https://rahulshettyacademy.com/gq/graphql")
		.then().extract().response().asString();
		
		System.out.println(response);
		JsonPath js=new JsonPath(response);
		String characterName = js.getString("data,charatcter.name");
		Assert.assertEquals(characterName, "Martyna");
		
		
		// Mutation
		
		String newCharacter = "martyna";
		String mutationResponse= given().log().all()
				.header("Content-Type","application/json")
				.body("{\"query\":\"mutation($locationName:String!,$characterName: String!, $episodeName:String!)\\n{\\n createLocation(location : {name: $locationName, type: \\\"Southzone\\\", dimension:\\\"234\\\"})\\n{\\n  id\\n}\\n  createCharacter(character: {name: $characterName, type:\\\"awesome\\\",status:\\\"alive\\\",species:\\\"fantasy\\\", gender:\\\"female\\\",image:\\\"png\\\", originId: 30895,locationId: 30895}){\\n    id\\n  }\\n  createEpisode(episode: {name:$episodeName, air_date:\\\"September\\\", episode:\\\"Manifest\\\" })\\n{\\n  id\\n}\\n  deleteLocations(locationIds: [30896] )\\n  {\\n    locationsDeleted\\n  }\\n}\\n\\n\",\"variables\":{\"characterName\":\""+newCharacter+",\"locationName\":\"new zeland\",\"episodeName\":\"manifest\"}}\r\n"
						+ "")
				.when().post("https://rahulshettyacademy.com/gq/graphql")
				.then().extract().response().asString();
				
				System.out.println(mutationResponse);
		
		
	}

}
