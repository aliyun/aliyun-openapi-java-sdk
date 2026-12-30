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

package com.aliyuncs.quotas.model.v20200510;

import com.aliyuncs.AcsResponse;
import com.aliyuncs.quotas.transform.v20200510.GetQuotaApplicationProgressInfoResponseUnmarshaller;
import com.aliyuncs.transform.UnmarshallerContext;

/**
 * @author auto create
 * @version 
 */
public class GetQuotaApplicationProgressInfoResponse extends AcsResponse {

	private String requestId;

	private Integer httpStatusCode;

	private String errorMsg;

	private String dynamicCode;

	private String dynamicMessage;

	private String errorCode;

	private Boolean success;

	private Module module;

	public String getRequestId() {
		return this.requestId;
	}

	public void setRequestId(String requestId) {
		this.requestId = requestId;
	}

	public Integer getHttpStatusCode() {
		return this.httpStatusCode;
	}

	public void setHttpStatusCode(Integer httpStatusCode) {
		this.httpStatusCode = httpStatusCode;
	}

	public String getErrorMsg() {
		return this.errorMsg;
	}

	public void setErrorMsg(String errorMsg) {
		this.errorMsg = errorMsg;
	}

	public String getDynamicCode() {
		return this.dynamicCode;
	}

	public void setDynamicCode(String dynamicCode) {
		this.dynamicCode = dynamicCode;
	}

	public String getDynamicMessage() {
		return this.dynamicMessage;
	}

	public void setDynamicMessage(String dynamicMessage) {
		this.dynamicMessage = dynamicMessage;
	}

	public String getErrorCode() {
		return this.errorCode;
	}

	public void setErrorCode(String errorCode) {
		this.errorCode = errorCode;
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

		private String status;

		private Integer percent;

		private String applicationId;

		private EstimatedApprovalDuration estimatedApprovalDuration;

		private ReminderInfo reminderInfo;

		public String getStatus() {
			return this.status;
		}

		public void setStatus(String status) {
			this.status = status;
		}

		public Integer getPercent() {
			return this.percent;
		}

		public void setPercent(Integer percent) {
			this.percent = percent;
		}

		public String getApplicationId() {
			return this.applicationId;
		}

		public void setApplicationId(String applicationId) {
			this.applicationId = applicationId;
		}

		public EstimatedApprovalDuration getEstimatedApprovalDuration() {
			return this.estimatedApprovalDuration;
		}

		public void setEstimatedApprovalDuration(EstimatedApprovalDuration estimatedApprovalDuration) {
			this.estimatedApprovalDuration = estimatedApprovalDuration;
		}

		public ReminderInfo getReminderInfo() {
			return this.reminderInfo;
		}

		public void setReminderInfo(ReminderInfo reminderInfo) {
			this.reminderInfo = reminderInfo;
		}

		public static class EstimatedApprovalDuration {

			private Integer duration;

			private String unit;

			public Integer getDuration() {
				return this.duration;
			}

			public void setDuration(Integer duration) {
				this.duration = duration;
			}

			public String getUnit() {
				return this.unit;
			}

			public void setUnit(String unit) {
				this.unit = unit;
			}
		}

		public static class ReminderInfo {

			private String nextRemindTime;

			private Boolean canRemind;

			private String reason;

			public String getNextRemindTime() {
				return this.nextRemindTime;
			}

			public void setNextRemindTime(String nextRemindTime) {
				this.nextRemindTime = nextRemindTime;
			}

			public Boolean getCanRemind() {
				return this.canRemind;
			}

			public void setCanRemind(Boolean canRemind) {
				this.canRemind = canRemind;
			}

			public String getReason() {
				return this.reason;
			}

			public void setReason(String reason) {
				this.reason = reason;
			}
		}
	}

	@Override
	public GetQuotaApplicationProgressInfoResponse getInstance(UnmarshallerContext context) {
		return	GetQuotaApplicationProgressInfoResponseUnmarshaller.unmarshall(this, context);
	}

	@Override
	public boolean checkShowJsonItemName() {
		return false;
	}
}
