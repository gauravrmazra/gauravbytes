package in.lineofcode.elasticsearch.rest;

import java.io.IOException;
import java.util.Collections;
import java.util.List;

import org.elasticsearch.client.node.NodeClient;
import org.elasticsearch.rest.BaseRestHandler;
import org.elasticsearch.rest.BytesRestResponse;
import org.elasticsearch.rest.RestHandler.Route;
import org.elasticsearch.rest.RestRequest;
import org.elasticsearch.rest.RestRequest.Method;
import org.elasticsearch.rest.RestStatus;
import org.elasticsearch.xcontent.XContentFactory;

/**
 * 
 * @author Gaurav Rai Mazra
 *
 */
public class HelloRestAction extends BaseRestHandler {

	public HelloRestAction() {
		super();
	}

	@Override
	public String getName() {
		return "HelloRestAction";
	}

	@Override
	public List<Route> routes() {
		return Collections.singletonList(new Route(Method.GET, "/_hello"));
	}

	@Override
	protected RestChannelConsumer prepareRequest(RestRequest request, NodeClient client) throws IOException {
		String clusterName = client.settings().get("cluster.name");

		return channel -> channel.sendResponse(new BytesRestResponse(RestStatus.OK, XContentFactory.jsonBuilder()
				.startObject().field("hello", "Hello from cluster: " + clusterName).endObject()));
	}

}
