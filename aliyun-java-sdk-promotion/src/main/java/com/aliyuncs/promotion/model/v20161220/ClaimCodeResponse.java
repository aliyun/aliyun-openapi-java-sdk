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

import com.aliyuncs.AcsResponse;
import com.aliyuncs.promotion.transform.v20161220.ClaimCodeResponseUnmarshaller;
import com.aliyuncs.transform.UnmarshallerContext;

/**
 * @author auto create
 * @version 
 */
public class ClaimCodeResponse extends AcsResponse {

	private String msg;

	private String code;

	private Integer restrictSingleUser;

	private String effectiveTime;

	private String promotionCode;

	private Long ownerId;

	private Integer restrictAllUser;

	private String activityCode;

	private Long ownerHid;

	private String expireTime;

	private Integer suitableCrow;

	private Integer niche;

	private Integer id;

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

	public Long getOwnerId() {
		return this.ownerId;
	}

	public void setOwnerId(Long ownerId) {
		this.ownerId = ownerId;
	}

	public Integer getRestrictAllUser() {
		return this.restrictAllUser;
	}

	public void setRestrictAllUser(Integer restrictAllUser) {
		this.restrictAllUser = restrictAllUser;
	}

	public String getActivityCode() {
		return this.activityCode;
	}

	public void setActivityCode(String activityCode) {
		this.activityCode = activityCode;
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

	public Integer getSuitableCrow() {
		return this.suitableCrow;
	}

	public void setSuitableCrow(Integer suitableCrow) {
		this.suitableCrow = suitableCrow;
	}

	public Integer getNiche() {
		return this.niche;
	}

	public void setNiche(Integer niche) {
		this.niche = niche;
	}

	public Integer getId() {
		return this.id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	@Override
	public ClaimCodeResponse getInstance(UnmarshallerContext context) {
		return	ClaimCodeResponseUnmarshaller.unmarshall(this, context);
	}
}
