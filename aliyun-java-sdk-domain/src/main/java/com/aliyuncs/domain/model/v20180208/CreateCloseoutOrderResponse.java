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

import java.util.List;
import java.util.Map;
import com.aliyuncs.AcsResponse;
import com.aliyuncs.domain.transform.v20180208.CreateCloseoutOrderResponseUnmarshaller;
import com.aliyuncs.transform.UnmarshallerContext;

/**
 * @author auto create
 * @version 
 */
public class CreateCloseoutOrderResponse extends AcsResponse {

	private String requestId;

	private Module module;

	public String getRequestId() {
		return this.requestId;
	}

	public void setRequestId(String requestId) {
		this.requestId = requestId;
	}

	public Module getModule() {
		return this.module;
	}

	public void setModule(Module module) {
		this.module = module;
	}

	public static class Module {

		private String requestId;

		private String domainName;

		private Map<Object,Object> bizIds;

		private String orderNo;

		private Boolean needPay;

		private String payUrl;

		private Map<Object,Object> extend;

		private Double orderSumMoney;

		private Double payMoney;

		private String outOrderNo;

		private List<Map<Object,Object>> ignoredDomains;

		private List<String> domainTradeRiskWarn;

		private List<String> buyerBlockTrade;

		private List<String> domainBlockTrade;

		private List<Long> realNameTemplate;

		public String getRequestId() {
			return this.requestId;
		}

		public void setRequestId(String requestId) {
			this.requestId = requestId;
		}

		public String getDomainName() {
			return this.domainName;
		}

		public void setDomainName(String domainName) {
			this.domainName = domainName;
		}

		public Map<Object,Object> getBizIds() {
			return this.bizIds;
		}

		public void setBizIds(Map<Object,Object> bizIds) {
			this.bizIds = bizIds;
		}

		public String getOrderNo() {
			return this.orderNo;
		}

		public void setOrderNo(String orderNo) {
			this.orderNo = orderNo;
		}

		public Boolean getNeedPay() {
			return this.needPay;
		}

		public void setNeedPay(Boolean needPay) {
			this.needPay = needPay;
		}

		public String getPayUrl() {
			return this.payUrl;
		}

		public void setPayUrl(String payUrl) {
			this.payUrl = payUrl;
		}

		public Map<Object,Object> getExtend() {
			return this.extend;
		}

		public void setExtend(Map<Object,Object> extend) {
			this.extend = extend;
		}

		public Double getOrderSumMoney() {
			return this.orderSumMoney;
		}

		public void setOrderSumMoney(Double orderSumMoney) {
			this.orderSumMoney = orderSumMoney;
		}

		public Double getPayMoney() {
			return this.payMoney;
		}

		public void setPayMoney(Double payMoney) {
			this.payMoney = payMoney;
		}

		public String getOutOrderNo() {
			return this.outOrderNo;
		}

		public void setOutOrderNo(String outOrderNo) {
			this.outOrderNo = outOrderNo;
		}

		public List<Map<Object,Object>> getIgnoredDomains() {
			return this.ignoredDomains;
		}

		public void setIgnoredDomains(List<Map<Object,Object>> ignoredDomains) {
			this.ignoredDomains = ignoredDomains;
		}

		public List<String> getDomainTradeRiskWarn() {
			return this.domainTradeRiskWarn;
		}

		public void setDomainTradeRiskWarn(List<String> domainTradeRiskWarn) {
			this.domainTradeRiskWarn = domainTradeRiskWarn;
		}

		public List<String> getBuyerBlockTrade() {
			return this.buyerBlockTrade;
		}

		public void setBuyerBlockTrade(List<String> buyerBlockTrade) {
			this.buyerBlockTrade = buyerBlockTrade;
		}

		public List<String> getDomainBlockTrade() {
			return this.domainBlockTrade;
		}

		public void setDomainBlockTrade(List<String> domainBlockTrade) {
			this.domainBlockTrade = domainBlockTrade;
		}

		public List<Long> getRealNameTemplate() {
			return this.realNameTemplate;
		}

		public void setRealNameTemplate(List<Long> realNameTemplate) {
			this.realNameTemplate = realNameTemplate;
		}
	}

	@Override
	public CreateCloseoutOrderResponse getInstance(UnmarshallerContext context) {
		return	CreateCloseoutOrderResponseUnmarshaller.unmarshall(this, context);
	}

	@Override
	public boolean checkShowJsonItemName() {
		return false;
	}
}
