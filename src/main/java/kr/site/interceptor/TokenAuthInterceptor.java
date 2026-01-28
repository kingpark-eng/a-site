package kr.site.interceptor;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.web.servlet.handler.HandlerInterceptorAdapter;

public class TokenAuthInterceptor extends HandlerInterceptorAdapter{
	
	@Override
	public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler)
			throws Exception {

		String auth = request.getHeader("Authorization");

		if (auth == null || !auth.startsWith("Bearer ")) {
			response.sendError(HttpServletResponse.SC_UNAUTHORIZED, "No Token");
			return false;
		}

		String token = auth.substring(7);

		// 실제로는 JWT 검증 로직
		if (!"VALID_TOKEN".equals(token)) {
			response.sendError(HttpServletResponse.SC_UNAUTHORIZED, "Invalid Token");
			return false;
		}

		return true;
	}
}
