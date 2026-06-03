package seleniumJava.preconditions;

import seleniumJava.constants.SampleConstants;
import seleniumJava.contexts.SampleContext;

/**
 * Precondition class - fetches/prepares test data before execution.
 */
public class PRE_FetchSampleData {

	public SampleContext getContext() {
		SampleContext context = new SampleContext();
		context.setUsername("tomsmith");
		context.setPassword("SuperSecretPassword!");
		context.setBaseUrl(SampleConstants.BASE_URL);
		return context;
	}
}
