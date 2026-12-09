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
import com.aliyuncs.domain.transform.v20180208.PushDomainsResponseUnmarshaller;
import com.aliyuncs.transform.UnmarshallerContext;

/**
 * @author auto create
 * @version 
 */
public class PushDomainsResponse extends AcsResponse {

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

		private String pushNo;

		private String outBizId;

		private Boolean success;

		private List<PUSH失败结果> failedResults;

		private List<String> successDomains;

		public String getPushNo() {
			return this.pushNo;
		}

		public void setPushNo(String pushNo) {
			this.pushNo = pushNo;
		}

		public String getOutBizId() {
			return this.outBizId;
		}

		public void setOutBizId(String outBizId) {
			this.outBizId = outBizId;
		}

		public Boolean getSuccess() {
			return this.success;
		}

		public void setSuccess(Boolean success) {
			this.success = success;
		}

		public List<PUSH失败结果> getFailedResults() {
			return this.failedResults;
		}

		public void setFailedResults(List<PUSH失败结果> failedResults) {
			this.failedResults = failedResults;
		}

		public List<String> getSuccessDomains() {
			return this.successDomains;
		}

		public void setSuccessDomains(List<String> successDomains) {
			this.successDomains = successDomains;
		}

		public static class PUSH失败结果 {

			private String domainName;

			private String errorMsg;

			private String errorCode;

			public String getDomainName() {
				return this.domainName;
			}

			public void setDomainName(String domainName) {
				this.domainName = domainName;
			}

			public String getErrorMsg() {
				return this.errorMsg;
			}

			public void setErrorMsg(String errorMsg) {
				this.errorMsg = errorMsg;
			}

			public String getErrorCode() {
				return this.errorCode;
			}

			public void setErrorCode(String errorCode) {
				this.errorCode = errorCode;
			}
		}
	}

	@Override
	public PushDomainsResponse getInstance(UnmarshallerContext context) {
		return	PushDomainsResponseUnmarshaller.unmarshall(this, context);
	}

	@Override
	public boolean checkShowJsonItemName() {
		return false;
	}
}
