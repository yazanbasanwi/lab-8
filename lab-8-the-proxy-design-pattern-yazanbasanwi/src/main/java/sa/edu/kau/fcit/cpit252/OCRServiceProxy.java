package sa.edu.kau.fcit.cpit252;

import scala.collection.concurrent.Map;

// Proxy for OCR service with rate limiting
public class OCRServiceProxy implements OCRService{
private final OCRService realService;
private final String key;
private final int MAX_REQUESTS = 3;
private Map<String, Integer> requestCounts;

public OCRServiceProxy(String  datapath, String key) {
    this.realService new OCRServiceProxy(dataPath);
    this.key = key;
    this.requestCounts = new HashMap<>();
}



    @Override
    public String recognizeText(String imagePath, String language) throws Exception {
     int requestCount= this.requestCounts.getOrDefault(this.key, 1);  
     if (requestCount<= MAX_REQUESTS){
        this.requestCounts.put(this.key, requestCount + 1);
        return this.realService.recognizeText(imagePath, language);
     } else {
        throw new Exception("you have sent too many request to our service" + "request, please create an account and slect a paid plan ");
     }
     
    }
}
