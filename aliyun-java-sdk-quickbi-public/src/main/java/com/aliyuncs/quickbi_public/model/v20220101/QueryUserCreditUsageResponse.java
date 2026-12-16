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

package com.aliyuncs.quickbi_public.model.v20220101;

import java.util.List;
import com.aliyuncs.AcsResponse;
import com.aliyuncs.quickbi_public.transform.v20220101.QueryUserCreditUsageResponseUnmarshaller;
import com.aliyuncs.transform.UnmarshallerContext;

/**
 * @author auto create
 * @version 
 */
public class QueryUserCreditUsageResponse extends AcsResponse {

	private String requestId;

	private Boolean success;

	private Result result;

	public String getRequestId() {
		return this.requestId;
	}

	public void setRequestId(String requestId) {
		this.requestId = requestId;
	}

	public Boolean getSuccess() {
		return this.success;
	}

	public void setSuccess(Boolean success) {
		this.success = success;
	}

	public Result getResult() {
		return this.result;
	}

	public void setResult(Result result) {
		this.result = result;
	}

	public static class Result {

		private Boolean hasMore;

		private Integer pageNum;

		private Integer pageSize;

		private Long total;

		private List<RecordsItem> records;

		public Boolean getHasMore() {
			return this.hasMore;
		}

		public void setHasMore(Boolean hasMore) {
			this.hasMore = hasMore;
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

		public Long getTotal() {
			return this.total;
		}

		public void setTotal(Long total) {
			this.total = total;
		}

		public List<RecordsItem> getRecords() {
			return this.records;
		}

		public void setRecords(List<RecordsItem> records) {
			this.records = records;
		}

		public static class RecordsItem {

			private Double remainingCredit;

			private Double consumeProgress;

			private String userId;

			private String nick;

			private Double usedCredit;

			private String yunAccount;

			private Double creditLimit;

			public Double getRemainingCredit() {
				return this.remainingCredit;
			}

			public void setRemainingCredit(Double remainingCredit) {
				this.remainingCredit = remainingCredit;
			}

			public Double getConsumeProgress() {
				return this.consumeProgress;
			}

			public void setConsumeProgress(Double consumeProgress) {
				this.consumeProgress = consumeProgress;
			}

			public String getUserId() {
				return this.userId;
			}

			public void setUserId(String userId) {
				this.userId = userId;
			}

			public String getNick() {
				return this.nick;
			}

			public void setNick(String nick) {
				this.nick = nick;
			}

			public Double getUsedCredit() {
				return this.usedCredit;
			}

			public void setUsedCredit(Double usedCredit) {
				this.usedCredit = usedCredit;
			}

			public String getYunAccount() {
				return this.yunAccount;
			}

			public void setYunAccount(String yunAccount) {
				this.yunAccount = yunAccount;
			}

			public Double getCreditLimit() {
				return this.creditLimit;
			}

			public void setCreditLimit(Double creditLimit) {
				this.creditLimit = creditLimit;
			}
		}
	}

	@Override
	public QueryUserCreditUsageResponse getInstance(UnmarshallerContext context) {
		return	QueryUserCreditUsageResponseUnmarshaller.unmarshall(this, context);
	}

	@Override
	public boolean checkShowJsonItemName() {
		return false;
	}
}
