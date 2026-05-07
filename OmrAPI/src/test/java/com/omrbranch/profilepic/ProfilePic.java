package com.omrbranch.profilepic;

import java.io.File;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class ProfilePic {
	public static void main(String[] args) {
		
		File file = new File(System.getProperty("user.dir")+ "\\src\\test\\resources\\v.jpg");
		Response response = RestAssured.given().headers("accept", "application/json").headers("Authorization", "Bearer eyJ0eXAiOiJKV1QiLCJhbGciOiJSUzI1NiIsImp0aSI6Ijk4ZTE4MjhlNzk2ZjdhNDk1NDgzMzY1MDNkOTgzNjYwZWFiZjVkZDQyM2I4YjdkYThhMjdjODIyMDRmMTQwM2JiNmNjYTk4NzM4M2ZkMTQ1In0.eyJhdWQiOiIzIiwianRpIjoiOThlMTgyOGU3OTZmN2E0OTU0ODMzNjUwM2Q5ODM2NjBlYWJmNWRkNDIzYjhiN2RhOGEyN2M4MjIwNGYxNDAzYmI2Y2NhOTg3MzgzZmQxNDUiLCJpYXQiOjE3NzY3NTAxMjEsIm5iZiI6MTc3Njc1MDEyMSwiZXhwIjoxODA4Mjg2MTIxLCJzdWIiOiI3MDYiLCJzY29wZXMiOltdfQ.aWD4IPVCfIFmtrqgBs1ECoVnzakqaePtbFUBYkLePEr4DcKJFJYpLhFp0PGF1CDVAT8O-uTLfxKqJCmTSSIORCbCFtg3s5xeeSNibInD-RDQUag9NxlP8OQ111AwT0JCnBHUSemJkaIsvXSIjeRJsut3-93kEeor4Tx_0vQMIYQ6z_zJDzzEpA2SnnmTRZIQIDbzto9UJZnvnyS-o3T3hPpR7O6oSvu9IYyGfkznfvMlX9-x2yLjkk65WP4vjeK_bVZKf9x5jrrxTBSceQOwIMC_xwfTHsNE52TTl6L0uJqslPcc680vrIZm25SZedaaXzH6a_XE7brv-yl0ZhFPnrfj1wIgwgL59ExE-cs7j1HsQIx9UI-7bwvHYipxXu9vpqw3qRAYeZfxBc22-h_DnHTr7lxScI1oZr5P8tXQ67mdBlY4yHJKFTdBjomigmkn9HqBtZ5lDe6TGMkrwloMUrgCqJ_DTT5kq_iQ4DVUyXlF89IJZM1hdXMcU2Gn6_PzaawSDyPDf9MHUF_9ymqwVWDRQQaywkcP0DMFzRyyTiB2Dh6k4MF7gbRuVNf7kTpZnUikdtGtfOhDLBYAxuCmeuMfFFQQ3MAJP2hbeLb2O9SKBUUVwq1kw14kCnWA6ZEfieH7cssC-g5FXoGprNu9XViUt0nTSpLuSRI3t0QbfIk")
		.headers("Content-Type", "multipart/form-data").multiPart("profile_picture", file).post("https://omrbranch.com/api/changeProfilePic");
		
		
		response.prettyPrint();
		
	}

}
