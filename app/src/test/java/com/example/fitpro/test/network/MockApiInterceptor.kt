//package com.example.fitpro.test.network
//
//import okhttp3.Interceptor
//import okhttp3.MediaType.Companion.toMediaType
//import okhttp3.Protocol
//import okhttp3.Response
//import okhttp3.ResponseBody.Companion.toResponseBody
//
///**
// * Mock API interceptor for testing network requests
// * Returns predefined responses based on request URL
// */
//class MockApiInterceptor : Interceptor {
//
//    private val mockResponses = mutableMapOf<String, MockResponse>()
//
//    data class MockResponse(
//        val code: Int = 200,
//        val body: String,
//        val headers: Map<String, String> = emptyMap()
//    )
//
//    fun addMockResponse(urlPattern: String, response: MockResponse) {
//        mockResponses[urlPattern] = response
//    }
//
//    fun clearMockResponses() {
//        mockResponses.clear()
//    }
//
//    override fun intercept(chain: Interceptor.Chain): Response {
//        val request = chain.request()
//        val url = request.url.toString()
//
//        // Find matching mock response
//        val mockResponse = mockResponses.entries.firstOrNull { (pattern, _) ->
//            url.contains(pattern)
//        }?.value
//
//        return if (mockResponse != null) {
//            Response.Builder()
//                .code(mockResponse.code)
//                .message(if (mockResponse.code == 200) "OK" else "Error")
//                .request(request)
//                .protocol(Protocol.HTTP_1_1)
//                .body(mockResponse.body.toResponseBody("application/json".toMediaType()))
//                .apply {
//                    mockResponse.headers.forEach { (key, value) ->
//                        addHeader(key, value)
//                    }
//                }
//                .build()
//        } else {
//            // If no mock response, proceed with actual request
//            chain.proceed(request)
//        }
//    }
//
//    companion object {
//        // Helper methods to create common responses
//        fun successResponse(body: String) = MockResponse(200, body)
//        fun errorResponse(code: Int = 500, message: String = "Internal Server Error") =
//            MockResponse(code, """{"success": false, "message": "$message"}""")
//        fun notFoundResponse() = MockResponse(404, """{"success": false, "message": "Not Found"}""")
//        fun unauthorizedResponse() = MockResponse(401, """{"success": false, "message": "Unauthorized"}""")
//    }
//}
