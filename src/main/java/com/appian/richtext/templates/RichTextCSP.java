package com.appian.richtext.templates;

import com.appian.connectedsystems.simplified.sdk.configuration.SimpleConfiguration;
import com.appian.connectedsystems.simplified.sdk.connectiontesting.SimpleTestableConnectedSystemTemplate;
import com.appian.connectedsystems.templateframework.sdk.ExecutionContext;
import com.appian.connectedsystems.templateframework.sdk.TemplateId;
import com.appian.connectedsystems.templateframework.sdk.connectiontesting.TestConnectionResult;


@TemplateId(name = "RichTextCSP")
public class RichTextCSP extends SimpleTestableConnectedSystemTemplate {
  public static final String MOCK_NEWS_CORP_PASSWORD= "mockNewsCorpPassword";

  @Override
  protected SimpleConfiguration getConfiguration(
      SimpleConfiguration simpleConfiguration, ExecutionContext executionContext) {
    return simpleConfiguration.setProperties(
        textProperty(MOCK_NEWS_CORP_PASSWORD)
            .label("Password for Mock_News_Corp authentication")
            .instructionText("Just a mock simulation of 3rd party API call.")
            .isRequired(true)
            .isImportCustomizable(true)
            .build()
    );
  }

  @Override
  protected TestConnectionResult testConnection(SimpleConfiguration configuration, ExecutionContext executionContext) {
    return TestConnectionResult.success();
  }
}
