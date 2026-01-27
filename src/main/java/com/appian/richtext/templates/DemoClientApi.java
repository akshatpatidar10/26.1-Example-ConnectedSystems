package com.appian.richtext.templates;

import java.util.HashMap;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.appian.connectedsystems.simplified.sdk.SimpleClientApi;
import com.appian.connectedsystems.simplified.sdk.SimpleClientApiRequest;
import com.appian.connectedsystems.templateframework.sdk.ClientApiResponse;
import com.appian.connectedsystems.templateframework.sdk.ExecutionContext;
import com.appian.connectedsystems.templateframework.sdk.TemplateId;

@TemplateId(name = "DemoClientApi")
public class DemoClientApi extends SimpleClientApi {

  Logger logger = LoggerFactory.getLogger(DemoClientApi.class);

  @Override
  protected ClientApiResponse execute(
    SimpleClientApiRequest simpleClientApiRequest, ExecutionContext executionContext) {

    System.out.println("----------------------simpleClientApiRequest's payload-----------------------");
    logger.error(simpleClientApiRequest.getPayload().toString());
    
    System.out.println("----------------------simpleClientApiRequest's securedPayload-----------------------");
    logger.error(simpleClientApiRequest.getSecuredPayload().toString());

    Map<String, Object> res = new HashMap<>();
    res.put("payload", simpleClientApiRequest.getPayload().toString());
    res.put("secured", simpleClientApiRequest.getSecuredPayload().toString());

    return new ClientApiResponse(res);
  }
}
