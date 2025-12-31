package sa.edu.kau.fcit.cpit252;

import java.util.HashMap;
import java.util.Map;

// Proxy for OCR service with rate limiting
public class OCRServiceProxy implements OCRService {
    private final OCRService realService;
    private final String Key;
    // Maximum number of requests 
    private final int MAX_REQUESTS=3;
    private Map<String, Integer> requestCounts;

public OCRServiceProxy(String  dataPath, String Key) {
       this.realService= new RealOCRService(dataPath);
       this.Key=Key;
       this.requestCounts=new HashMap<>();
}

  @Override
  public String recognizeText(String imagePath , String language)throws Exception {
//check for how many req
        int requestCounts = this.requestCounts.getOrDefault(Key, 0);
        if (requestCounts <= MAX_REQUESTS) {
            //increse
            this.requestCounts.put(this.Key, requestCounts + 1);

            return this.recognizeText(imagePath, language);

  }else{ throw new Exception("you have sent too many requests to our survice to send more " + "requests please create an account and select a paid plan");
  }}}
  

