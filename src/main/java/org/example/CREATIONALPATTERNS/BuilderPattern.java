package org.example.CREATIONALPATTERNS;


class HttpRequest{

    //required
    private final String url;

    //Optional
    private final String method;
    private final String header;
    private final long timeOutSeconds;
    private final String body;
    private final int retries;

    private HttpRequest(HttpRequestBuilder httpRequestBuilder){
        this.url = httpRequestBuilder.url;
        this.header = httpRequestBuilder.header;
        this.method = httpRequestBuilder.method;
        this.timeOutSeconds = httpRequestBuilder.timeOutSeconds;
        this.body = httpRequestBuilder.body;
        this.retries = httpRequestBuilder.retries;
    }



    static class HttpRequestBuilder {

        //required
        private String url;

        //Optional
        private String method;
        private String header;
        private long timeOutSeconds;
        private String body;
        private int retries;

        public HttpRequestBuilder(String url) {
            this.url = url;
        }

        public HttpRequestBuilder withMethod(String method) {
            this.method = method;
            return this;
        }

        HttpRequestBuilder withHeader(String header) {
            this.header = header;
            return this;
        }

        public HttpRequestBuilder withTimeoutInSeconds(long timeoutInSeconds) {
            this.timeOutSeconds = timeoutInSeconds;
            return this;
        }

        public HttpRequestBuilder withBody(String body) {
            this.body = body;
            return this;
        }

        public HttpRequestBuilder withRetries(int retries) {
            this.retries = retries;
            return this;
        }

        public HttpRequest build(){
            return new HttpRequest(this);
        }

    }
}
public class BuilderPattern {
    static void main() {
        HttpRequest httpRequest = new HttpRequest.HttpRequestBuilder("https://api.example.com").build();
        HttpRequest httpRequestWithHeader = new HttpRequest.HttpRequestBuilder("https://api.example.com").withHeader("GET").build();

        System.out.println(httpRequest.toString());
        System.out.println(httpRequestWithHeader.toString());
    }


}
