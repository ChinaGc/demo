//package org.paylatermall.web;
//
//import java.io.File;
//
//import org.springframework.core.io.FileSystemResource;
//import org.springframework.http.HttpEntity;
//import org.springframework.http.HttpHeaders;
//import org.springframework.http.MediaType;
//import org.springframework.http.RequestEntity;
//import org.springframework.http.ResponseEntity;
//import org.springframework.util.LinkedMultiValueMap;
//import org.springframework.util.MultiValueMap;
//import org.springframework.web.client.RestTemplate;
//
//import cn.hutool.core.util.IdUtil;
//import cn.hutool.json.JSONObject;
//
//public class ImportImage {
//
//	public static void main(String[] args) {
//
//		File dir = new File("C:\\Users\\Administrator\\Desktop\\金富\\银行图标");
//
//		File[] listFiles = dir.listFiles();
//
//		RestTemplate restTemplate = new RestTemplate();
//
//		for (File file : listFiles) {
//			String name = file.getName();
//			String bankName = normalizeFileName(name);
//			// 1. 构造请求头
//			String bankIcon = upload(restTemplate, file);
//			System.out.println(bankIcon);
//
//			HttpHeaders headers = new HttpHeaders();
//			headers.setContentType(MediaType.APPLICATION_JSON);
//			headers.add("Authorization", "5e419d0f77b54f5083bde860c7599c4c");
//
//			JSONObject requestBody = new JSONObject();
//			requestBody.set("bankName", bankName);
//			requestBody.set("iconUrl", bankIcon);
//
//			HttpEntity<JSONObject> requestEntity = new HttpEntity<>(requestBody, headers);
//
//			JSONObject forObject = restTemplate.postForObject(
//					"https://admin-console.gohxh.com/admin-api/trade/bankinfo/create", requestEntity, JSONObject.class);
//		}
//	}
//
//	private static String upload(RestTemplate restTemplate, File file) {
//		HttpHeaders headers = new HttpHeaders();
//		headers.setContentType(MediaType.MULTIPART_FORM_DATA);
//		headers.add("Authorization", "5e419d0f77b54f5083bde860c7599c4c");
//
//		// 2. 构造请求体
//		MultiValueMap<String, Object> body = new LinkedMultiValueMap<>();
//		// 文件
//		FileSystemResource fileResource = new FileSystemResource(file);
//		body.add("file", fileResource);
//
//		// 额外参数
//		String path = replaceFileNameWithUuid(file.getName());
//		// System.out.println("path=" + path);
//		body.add("path", path);
//
//		// 3. 组装请求
//		HttpEntity<MultiValueMap<String, Object>> requestEntity = new HttpEntity<>(body, headers);
//
//		// 4. 发送请求
//		String url = "https://admin-console.gohxh.com/admin-api/infra/file/upload";
//		ResponseEntity<JSONObject> response = restTemplate.postForEntity(url, requestEntity, JSONObject.class);
//		String fileUrl = response.getBody().getStr("data");
//		return fileUrl;
//	}
//
//	public static String normalizeFileName(String fileName) {
//		if (fileName == null) {
//			return "";
//		}
//
//		// 1. 去除后缀（取最后一个 . 之前的内容）
//		int dotIndex = fileName.lastIndexOf('.');
//		String nameWithoutExt = dotIndex > 0 ? fileName.substring(0, dotIndex) : fileName;
//
//		// 2. 只保留中文字符
//		String chineseOnly = nameWithoutExt.replaceAll("[^\\u4e00-\\u9fa5]", "");
//
//		// 3. 如果以“银行”开头，去掉“银行”
//		if (chineseOnly.startsWith("银行")) {
//			chineseOnly = chineseOnly.substring(2);
//		}
//
//		return chineseOnly;
//	}
//
//	public static String replaceFileNameWithUuid(String fileName) {
//		if (fileName == null) {
//			return "";
//		}
//
//		// 获取后缀（包含 .）
//		String extension = "";
//		int dotIndex = fileName.lastIndexOf('.');
//		if (dotIndex > -1 && dotIndex < fileName.length() - 1) {
//			extension = fileName.substring(dotIndex);
//		}
//
//		// 生成 UUID（去掉 - 更适合作为文件名）
//		String uuid = IdUtil.fastSimpleUUID();
//
//		return uuid + extension;
//	}
//
//}
