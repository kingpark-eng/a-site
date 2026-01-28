package kr.site.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class BServerClientService {
	
	@Autowired
	private RestTemplate restTemplate;

	@Value("${bserver.url}")
	private String bServerUrl;
	
    // 메모리에 키 캐시 (A 서버 기준)
    private volatile String cachedInternalKey;
    
	public String callBResource() {
		String key = callBAuth(); // 1회 or 만료 시만 호출

		HttpHeaders headers = new HttpHeaders();
		headers.set("X-Client-Id", "A-SERVER");
		headers.set("X-Internal-Key", key);

		HttpEntity<Void> entity = new HttpEntity<>(headers);

		ResponseEntity<String> response = restTemplate.exchange(bServerUrl + "/internal/resource", HttpMethod.GET,
				entity, String.class);

		return response.getBody();
	}
	
    public String callBAuth() {

        // 이미 키가 있으면 그대로 사용
        if (cachedInternalKey != null) {
            return cachedInternalKey;
        }

        HttpHeaders headers = new HttpHeaders();
        headers.set("X-Client-Id", "A-SERVER");

        HttpEntity<Void> entity = new HttpEntity<>(headers);

        ResponseEntity<String> response =
            restTemplate.exchange(
                bServerUrl + "/internal/auth",
                HttpMethod.POST,
                entity,
                String.class
            );

        cachedInternalKey = response.getBody();
        return cachedInternalKey;
    }
}
