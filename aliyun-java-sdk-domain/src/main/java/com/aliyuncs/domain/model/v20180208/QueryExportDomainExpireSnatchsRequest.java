/*
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 * http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package com.aliyuncs.domain.model.v20180208;

import com.aliyuncs.RpcAcsRequest;
import java.util.List;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import com.aliyuncs.http.ProtocolType;
import com.aliyuncs.http.MethodType;
import com.aliyuncs.domain.Endpoint;

/**
 * @author auto create
 * @version 
 */
public class QueryExportDomainExpireSnatchsRequest extends RpcAcsRequest<QueryExportDomainExpireSnatchsResponse> {
	   

	private Long currentId;

	@SerializedName("dataSources")
	private List<String> dataSources;

	private String nextToken;

	private Integer pageSize;

	private Integer maxResults;
	public QueryExportDomainExpireSnatchsRequest() {
		super("Domain", "2018-02-08", "QueryExportDomainExpireSnatchs", "Domain");
		setProtocol(ProtocolType.HTTPS);
		setMethod(MethodType.POST);
		try {
			com.aliyuncs.AcsRequest.class.getDeclaredField("productEndpointMap").set(this, Endpoint.endpointMap);
			com.aliyuncs.AcsRequest.class.getDeclaredField("productEndpointRegional").set(this, Endpoint.endpointRegionalType);
		} catch (Exception e) {}
	}

	public Long getCurrentId() {
		return this.currentId;
	}

	public void setCurrentId(Long currentId) {
		this.currentId = currentId;
		if(currentId != null){
			putQueryParameter("CurrentId", currentId.toString());
		}
	}

	public List<String> getDataSources() {
		return this.dataSources;
	}

	public void setDataSources(List<String> dataSources) {
		this.dataSources = dataSources;	
		if (dataSources != null) {
			putQueryParameter("DataSources" , new Gson().toJson(dataSources));
		}	
	}

	public String getNextToken() {
		return this.nextToken;
	}

	public void setNextToken(String nextToken) {
		this.nextToken = nextToken;
		if(nextToken != null){
			putQueryParameter("NextToken", nextToken);
		}
	}

	public Integer getPageSize() {
		return this.pageSize;
	}

	public void setPageSize(Integer pageSize) {
		this.pageSize = pageSize;
		if(pageSize != null){
			putQueryParameter("PageSize", pageSize.toString());
		}
	}

	public Integer getMaxResults() {
		return this.maxResults;
	}

	public void setMaxResults(Integer maxResults) {
		this.maxResults = maxResults;
		if(maxResults != null){
			putQueryParameter("MaxResults", maxResults.toString());
		}
	}

	@Override
	public Class<QueryExportDomainExpireSnatchsResponse> getResponseClass() {
		return QueryExportDomainExpireSnatchsResponse.class;
	}

}
