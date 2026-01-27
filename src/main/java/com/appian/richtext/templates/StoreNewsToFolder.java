package com.appian.richtext.templates;

import java.nio.charset.StandardCharsets;
import java.util.Map;
import java.util.UUID;

import com.appian.connectedsystems.simplified.sdk.SimpleClientApi;
import com.appian.connectedsystems.simplified.sdk.SimpleClientApiRequest;
import com.appian.connectedsystems.templateframework.sdk.ClientApiResponse;
import com.appian.connectedsystems.templateframework.sdk.ExecutionContext;
import com.appian.connectedsystems.templateframework.sdk.TemplateId;
import com.appiancorp.suiteapi.content.ContentConstants;
import com.appiancorp.suiteapi.content.ContentService;
import com.appiancorp.suiteapi.content.ContentUploadOutputStream;
import com.appiancorp.suiteapi.knowledge.Document;
import com.appiancorp.suiteapi.type.TypedValue;
import com.appiancorp.type.AppianTypeLong;


@TemplateId(name="StoreNewsApi")
public class StoreNewsToFolder extends SimpleClientApi {
  private final ContentService contentService;

  public StoreNewsToFolder(ContentService contentService){
    this.contentService = contentService;
  }
  @Override
  protected ClientApiResponse execute(SimpleClientApiRequest simpleClientApiRequest, ExecutionContext executionContext) {

    String newsPayload = (String)simpleClientApiRequest.getPayload().getOrDefault("news", "{}");
    Boolean canAddNewNews = (Boolean)simpleClientApiRequest.getSecuredPayload().getOrDefault("canAddNews", false);
    TypedValue folderCons = (TypedValue)simpleClientApiRequest.getSecuredPayload().getOrDefault("saveNewsToFolder", new TypedValue());

    if(folderCons.getValue() == null){
      throw new IllegalStateException("saveNewsToFolder should be null.");
    }

    if(!AppianTypeLong.FOLDER.equals(folderCons.getTypeRef().getId())){
      throw new IllegalStateException("saveNewsToFolder should be set to a constant pointing to a folder.");
    }

    if(canAddNewNews){
      Document newsDoc = new Document();
      newsDoc.setName(UUID.randomUUID().toString());
      newsDoc.setExtension("json");
      newsDoc.setParent((Long)folderCons.getValue());

      try (ContentUploadOutputStream cos = contentService.uploadDocument(newsDoc, ContentConstants.UNIQUE_NONE)) {
        cos.write(newsPayload.getBytes(StandardCharsets.UTF_8));
        Long newsDocId = cos.getContentId();

        return new ClientApiResponse(
            Map.of(
                "newsDocId", newsDocId
            )
        );
      } catch (Exception e) {
        throw new RuntimeException("Failed to store news to folder.");
      }

    }
    throw new IllegalStateException("You don't have permission to add news.");
  }
}
