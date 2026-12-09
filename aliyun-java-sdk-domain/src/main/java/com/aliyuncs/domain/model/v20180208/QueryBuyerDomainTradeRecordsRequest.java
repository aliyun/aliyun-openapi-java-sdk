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
public class QueryBuyerDomainTradeRecordsRequest extends RpcAcsRequest<QueryBuyerDomainTradeRecordsResponse> {
	   

	@SerializedName("statusList")
	private List<String> statusList;

	private String sorter;

	private Float endPrice;

	private Long pageNum;

	private String startDate;

	private Float startPrice;

	private Long pageSize;

	@SerializedName("suffixList")
	private List<String> suffixList;

	@SerializedName("domainNameList")
	private List<String> domainNameList;

	@SerializedName("bizIdList")
	private List<String> bizIdList;

	@SerializedName("tradeTypeList")
	private List<String> tradeTypeList;

	private String endDate;
	public QueryBuyerDomainTradeRecordsRequest() {
		super("Domain", "2018-02-08", "QueryBuyerDomainTradeRecords", "Domain");
		setProtocol(ProtocolType.HTTPS);
		setMethod(MethodType.POST);
		try {
			com.aliyuncs.AcsRequest.class.getDeclaredField("productEndpointMap").set(this, Endpoint.endpointMap);
			com.aliyuncs.AcsRequest.class.getDeclaredField("productEndpointRegional").set(this, Endpoint.endpointRegionalType);
		} catch (Exception e) {}
	}

	public List<String> getStatusList() {
		return this.statusList;
	}

	public void setStatusList(List<String> statusList) {
		this.statusList = statusList;	
		if (statusList != null) {
			putQueryParameter("StatusList" , new Gson().toJson(statusList));
		}	
	}

	public String getSorter() {
		return this.sorter;
	}

	public void setSorter(String sorter) {
		this.sorter = sorter;
		if(sorter != null){
			putQueryParameter("Sorter", sorter);
		}
	}

	public Float getEndPrice() {
		return this.endPrice;
	}

	public void setEndPrice(Float endPrice) {
		this.endPrice = endPrice;
		if(endPrice != null){
			putQueryParameter("EndPrice", endPrice.toString());
		}
	}

	public Long getPageNum() {
		return this.pageNum;
	}

	public void setPageNum(Long pageNum) {
		this.pageNum = pageNum;
		if(pageNum != null){
			putQueryParameter("PageNum", pageNum.toString());
		}
	}

	public String getStartDate() {
		return this.startDate;
	}

	public void setStartDate(String startDate) {
		this.startDate = startDate;
		if(startDate != null){
			putQueryParameter("StartDate", startDate);
		}
	}

	public Float getStartPrice() {
		return this.startPrice;
	}

	public void setStartPrice(Float startPrice) {
		this.startPrice = startPrice;
		if(startPrice != null){
			putQueryParameter("StartPrice", startPrice.toString());
		}
	}

	public Long getPageSize() {
		return this.pageSize;
	}

	public void setPageSize(Long pageSize) {
		this.pageSize = pageSize;
		if(pageSize != null){
			putQueryParameter("PageSize", pageSize.toString());
		}
	}

	public List<String> getSuffixList() {
		return this.suffixList;
	}

	public void setSuffixList(List<String> suffixList) {
		this.suffixList = suffixList;	
		if (suffixList != null) {
			putQueryParameter("SuffixList" , new Gson().toJson(suffixList));
		}	
	}

	public List<String> getDomainNameList() {
		return this.domainNameList;
	}

	public void setDomainNameList(List<String> domainNameList) {
		this.domainNameList = domainNameList;	
		if (domainNameList != null) {
			putQueryParameter("DomainNameList" , new Gson().toJson(domainNameList));
		}	
	}

	public List<String> getBizIdList() {
		return this.bizIdList;
	}

	public void setBizIdList(List<String> bizIdList) {
		this.bizIdList = bizIdList;	
		if (bizIdList != null) {
			putQueryParameter("BizIdList" , new Gson().toJson(bizIdList));
		}	
	}

	public List<String> getTradeTypeList() {
		return this.tradeTypeList;
	}

	public void setTradeTypeList(List<String> tradeTypeList) {
		this.tradeTypeList = tradeTypeList;	
		if (tradeTypeList != null) {
			putQueryParameter("TradeTypeList" , new Gson().toJson(tradeTypeList));
		}	
	}

	public String getEndDate() {
		return this.endDate;
	}

	public void setEndDate(String endDate) {
		this.endDate = endDate;
		if(endDate != null){
			putQueryParameter("EndDate", endDate);
		}
	}

	@Override
	public Class<QueryBuyerDomainTradeRecordsResponse> getResponseClass() {
		return QueryBuyerDomainTradeRecordsResponse.class;
	}

}
