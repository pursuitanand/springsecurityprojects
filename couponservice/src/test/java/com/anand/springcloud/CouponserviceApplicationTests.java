package com.anand.springcloud;

import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.options;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.security.test.context.support.WithUserDetails;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
class CouponserviceApplicationTests {

	@Autowired
	MockMvc mvc;

	@Test
	void testGetCouponWithoutAuth_Forbidden() throws Exception {
		mvc.perform(get("/couponapi/coupons/SUPERSALE")).andExpect(status().isForbidden());
	}

	@Test
//	@WithMockUser(roles = { "USER" })
	@WithUserDetails("doug@bailey.com")
	void testGetCouponWithoutAuth_Success() throws Exception {
		mvc.perform(get("/couponapi/coupons/SUPERSALE")).andExpect(status().isOk()).andExpect(
				content().string("{\"id\":1,\"code\":\"SUPERSALE\",\"discount\":80.000,\"expDate\":\"12/12/2025\"}"));
	}

	@Test
	@WithMockUser(roles = { "ADMIN" })
	void testCreateCoupon_WithoutCSRF_Forbidden() throws Exception {
		mvc.perform(post("/couponapi/coupons")
				.content("{\"code\":\"SUPERSALE\",\"discount\":80.000,\"expDate\":\"12/12/2025\"}")
				.contentType(MediaType.APPLICATION_JSON)).andExpect(status().isForbidden());
	}

	@Test
	@WithMockUser(roles = { "ADMIN" })
	void testCreateCoupon_WithCSRF_Forbidden() throws Exception {
		mvc.perform(post("/couponapi/coupons")
				.content("{\"code\":\"SUPERSALECSRF\",\"discount\":80.000,\"expDate\":\"12/12/2025\"}")
				.contentType(MediaType.APPLICATION_JSON).with(csrf().asHeader())).andExpect(status().isOk());
	}

	@Test
	@WithMockUser(roles = { "USER" })
	void testCreateCoupon_NonAdminUser_Forbidden() throws Exception {
		mvc.perform(post("/couponapi/coupons")
				.content("{\"code\":\"SUPERSALECSRF\",\"discount\":80.000,\"expDate\":\"12/12/2025\"}")
				.contentType(MediaType.APPLICATION_JSON).with(csrf().asHeader())).andExpect(status().isForbidden());
	}

	@Test
	@WithMockUser(roles = { "USER" })
	void testCORS() throws Exception {
		mvc.perform(options("/couponapi/coupons").header("Access-Control-Request-Method","POST").header("Origin",
				"http://www.anand.com")).andExpect(status().isOk())
		.andExpect(header().exists("Access-Control_Allow_Origin"))
		.andExpect(header().string("Access-Control_Allow_Origin","*"))
		.andExpect(header().exists("Access-Control_Allow_Origin"))
		.andExpect(header().string("Access-Control_Allow_Origin","POST"));
				
	}

}
