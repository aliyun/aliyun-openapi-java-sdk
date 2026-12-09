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
import com.aliyuncs.AcsResponse;
import com.aliyuncs.domain.transform.v20180208.BatchQueryReceivedPushStatusResponseUnmarshaller;
import com.aliyuncs.transform.UnmarshallerContext;

/**
 * @author auto create
 * @version 
 */
public class BatchQueryReceivedPushStatusResponse extends AcsResponse {

	private String accessDeniedDetail;

	private String requestId;

	private Boolean allowRetry;

	private String nextToken;

	private Integer maxResults;

	private Long httpStatusCode;

	private Boolean success;

	private Module module;

	public String getAccessDeniedDetail() {
		return this.accessDeniedDetail;
	}

	public void setAccessDeniedDetail(String accessDeniedDetail) {
		this.accessDeniedDetail = accessDeniedDetail;
	}

	public String getRequestId() {
		return this.requestId;
	}

	public void setRequestId(String requestId) {
		this.requestId = requestId;
	}

	public Boolean getAllowRetry() {
		return this.allowRetry;
	}

	public void setAllowRetry(Boolean allowRetry) {
		this.allowRetry = allowRetry;
	}

	public String getNextToken() {
		return this.nextToken;
	}

	public void setNextToken(String nextToken) {
		this.nextToken = nextToken;
	}

	public Integer getMaxResults() {
		return this.maxResults;
	}

	public void setMaxResults(Integer maxResults) {
		this.maxResults = maxResults;
	}

	public Long getHttpStatusCode() {
		return this.httpStatusCode;
	}

	public void setHttpStatusCode(Long httpStatusCode) {
		this.httpStatusCode = httpStatusCode;
	}

	public Boolean getSuccess() {
		return this.success;
	}

	public void setSuccess(Boolean success) {
		this.success = success;
	}

	public Module getModule() {
		return this.module;
	}

	public void setModule(Module module) {
		this.module = module;
	}

	public static class Module {

		private List<Push接收状态结果> pushResults;

		public List<Push接收状态结果> getPushResults() {
			return this.pushResults;
		}

		public void setPushResults(List<Push接收状态结果> pushResults) {
			this.pushResults = pushResults;
		}

		public static class Push接收状态结果 {

			private String status;

			private String pushNo;

			private String statusDesc;

			private String domainList;

			private String outBizId;

			public String getStatus() {
				return this.status;
			}

			public void setStatus(String status) {
				this.status = status;
			}

			public String getPushNo() {
				return this.pushNo;
			}

			public void setPushNo(String pushNo) {
				this.pushNo = pushNo;
			}

			public String getStatusDesc() {
				return this.statusDesc;
			}

			public void setStatusDesc(String statusDesc) {
				this.statusDesc = statusDesc;
			}

			public String getDomainList() {
				return this.domainList;
			}

			public void setDomainList(String domainList) {
				this.domainList = domainList;
			}

			public String getOutBizId() {
				return this.outBizId;
			}

			public void setOutBizId(String outBizId) {
				this.outBizId = outBizId;
			}
		}
	}

	@Override
	public BatchQueryReceivedPushStatusResponse getInstance(UnmarshallerContext context) {
		return	BatchQueryReceivedPushStatusResponseUnmarshaller.unmarshall(this, context);
	}

	@Override
	public boolean checkShowJsonItemName() {
		return false;
	}
}
