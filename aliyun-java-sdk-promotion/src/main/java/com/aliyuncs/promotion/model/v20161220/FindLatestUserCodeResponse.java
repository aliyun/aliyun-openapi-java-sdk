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

package com.aliyuncs.promotion.model.v20161220;

import java.util.List;
import com.aliyuncs.AcsResponse;
import com.aliyuncs.promotion.transform.v20161220.FindLatestUserCodeResponseUnmarshaller;
import com.aliyuncs.transform.UnmarshallerContext;

/**
 * @author auto create
 * @version 
 */
public class FindLatestUserCodeResponse extends AcsResponse {

	private String msg;

	private String code;

	private List<PromotionCode> data;

	public String getMsg() {
		return this.msg;
	}

	public void setMsg(String msg) {
		this.msg = msg;
	}

	public String getCode() {
		return this.code;
	}

	public void setCode(String code) {
		this.code = code;
	}

	public List<PromotionCode> getData() {
		return this.data;
	}

	public void setData(List<PromotionCode> data) {
		this.data = data;
	}

	public static class PromotionCode {

		private String activityCode;

		private Integer restrictAllUser;

		private Long ownerHid;

		private String expireTime;

		private Integer restrictSingleUser;

		private String effectiveTime;

		private String promotionCode;

		private Integer niche;

		private Integer suitableCrow;

		private Integer id;

		private Long ownerId;

		public String getActivityCode() {
			return this.activityCode;
		}

		public void setActivityCode(String activityCode) {
			this.activityCode = activityCode;
		}

		public Integer getRestrictAllUser() {
			return this.restrictAllUser;
		}

		public void setRestrictAllUser(Integer restrictAllUser) {
			this.restrictAllUser = restrictAllUser;
		}

		public Long getOwnerHid() {
			return this.ownerHid;
		}

		public void setOwnerHid(Long ownerHid) {
			this.ownerHid = ownerHid;
		}

		public String getExpireTime() {
			return this.expireTime;
		}

		public void setExpireTime(String expireTime) {
			this.expireTime = expireTime;
		}

		public Integer getRestrictSingleUser() {
			return this.restrictSingleUser;
		}

		public void setRestrictSingleUser(Integer restrictSingleUser) {
			this.restrictSingleUser = restrictSingleUser;
		}

		public String getEffectiveTime() {
			return this.effectiveTime;
		}

		public void setEffectiveTime(String effectiveTime) {
			this.effectiveTime = effectiveTime;
		}

		public String getPromotionCode() {
			return this.promotionCode;
		}

		public void setPromotionCode(String promotionCode) {
			this.promotionCode = promotionCode;
		}

		public Integer getNiche() {
			return this.niche;
		}

		public void setNiche(Integer niche) {
			this.niche = niche;
		}

		public Integer getSuitableCrow() {
			return this.suitableCrow;
		}

		public void setSuitableCrow(Integer suitableCrow) {
			this.suitableCrow = suitableCrow;
		}

		public Integer getId() {
			return this.id;
		}

		public void setId(Integer id) {
			this.id = id;
		}

		public Long getOwnerId() {
			return this.ownerId;
		}

		public void setOwnerId(Long ownerId) {
			this.ownerId = ownerId;
		}
	}

	@Override
	public FindLatestUserCodeResponse getInstance(UnmarshallerContext context) {
		return	FindLatestUserCodeResponseUnmarshaller.unmarshall(this, context);
	}
}
