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
import com.aliyuncs.domain.transform.v20180208.QueryPendingPushListResponseUnmarshaller;
import com.aliyuncs.transform.UnmarshallerContext;

/**
 * @author auto create
 * @version 
 */
public class QueryPendingPushListResponse extends AcsResponse {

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

		private Integer totalCount;

		private Integer pageNum;

		private Integer pageSize;

		private List<待接收Push信息> pushList;

		public Integer getTotalCount() {
			return this.totalCount;
		}

		public void setTotalCount(Integer totalCount) {
			this.totalCount = totalCount;
		}

		public Integer getPageNum() {
			return this.pageNum;
		}

		public void setPageNum(Integer pageNum) {
			this.pageNum = pageNum;
		}

		public Integer getPageSize() {
			return this.pageSize;
		}

		public void setPageSize(Integer pageSize) {
			this.pageSize = pageSize;
		}

		public List<待接收Push信息> getPushList() {
			return this.pushList;
		}

		public void setPushList(List<待接收Push信息> pushList) {
			this.pushList = pushList;
		}

		public static class 待接收Push信息 {

			private String pushNo;

			private String tradeMoney;

			private String pushTime;

			private String sellerRemark;

			private String outBizId;

			private String domainList;

			private String expireTime;

			private Integer domainCount;

			public String getPushNo() {
				return this.pushNo;
			}

			public void setPushNo(String pushNo) {
				this.pushNo = pushNo;
			}

			public String getTradeMoney() {
				return this.tradeMoney;
			}

			public void setTradeMoney(String tradeMoney) {
				this.tradeMoney = tradeMoney;
			}

			public String getPushTime() {
				return this.pushTime;
			}

			public void setPushTime(String pushTime) {
				this.pushTime = pushTime;
			}

			public String getSellerRemark() {
				return this.sellerRemark;
			}

			public void setSellerRemark(String sellerRemark) {
				this.sellerRemark = sellerRemark;
			}

			public String getOutBizId() {
				return this.outBizId;
			}

			public void setOutBizId(String outBizId) {
				this.outBizId = outBizId;
			}

			public String getDomainList() {
				return this.domainList;
			}

			public void setDomainList(String domainList) {
				this.domainList = domainList;
			}

			public String getExpireTime() {
				return this.expireTime;
			}

			public void setExpireTime(String expireTime) {
				this.expireTime = expireTime;
			}

			public Integer getDomainCount() {
				return this.domainCount;
			}

			public void setDomainCount(Integer domainCount) {
				this.domainCount = domainCount;
			}
		}
	}

	@Override
	public QueryPendingPushListResponse getInstance(UnmarshallerContext context) {
		return	QueryPendingPushListResponseUnmarshaller.unmarshall(this, context);
	}

	@Override
	public boolean checkShowJsonItemName() {
		return false;
	}
}
