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

package com.aliyuncs.dds.model.v20151201;

import com.aliyuncs.RpcAcsRequest;
import com.aliyuncs.http.MethodType;
import com.aliyuncs.dds.Endpoint;

/**
 * @author auto create
 * @version 
 */
public class ModifyDBInstanceSpecRequest extends RpcAcsRequest<ModifyDBInstanceSpecResponse> {
	   

	private Long resourceOwnerId;

	private String dBInstanceStorage;

	private String extraParam;

	private String targetSecondaryZoneId;

	private String couponNo;

	private String targetZoneId;

	private String businessInfo;

	private String searchNodeClass;

	private Boolean dryRun;

	private Long ownerId;

	private String dBInstanceClass;

	private Long searchNodeCount;

	private String targetHiddenZoneId;

	private Boolean alignPrimaryZone;

	private String orderType;

	private String clientToken;

	private String readonlyReplicas;

	private String replicationFactor;

	private String deleteRoleIds;

	private String effectiveTime;

	private String dBInstanceId;

	private Boolean autoPay;

	private String resourceOwnerAccount;

	private String ownerAccount;

	private Long searchNodeStorage;

	private String targetVswitchId;
	public ModifyDBInstanceSpecRequest() {
		super("Dds", "2015-12-01", "ModifyDBInstanceSpec", "dds");
		setMethod(MethodType.POST);
		try {
			com.aliyuncs.AcsRequest.class.getDeclaredField("productEndpointMap").set(this, Endpoint.endpointMap);
			com.aliyuncs.AcsRequest.class.getDeclaredField("productEndpointRegional").set(this, Endpoint.endpointRegionalType);
		} catch (Exception e) {}
	}

	public Long getResourceOwnerId() {
		return this.resourceOwnerId;
	}

	public void setResourceOwnerId(Long resourceOwnerId) {
		this.resourceOwnerId = resourceOwnerId;
		if(resourceOwnerId != null){
			putQueryParameter("ResourceOwnerId", resourceOwnerId.toString());
		}
	}

	public String getDBInstanceStorage() {
		return this.dBInstanceStorage;
	}

	public void setDBInstanceStorage(String dBInstanceStorage) {
		this.dBInstanceStorage = dBInstanceStorage;
		if(dBInstanceStorage != null){
			putQueryParameter("DBInstanceStorage", dBInstanceStorage);
		}
	}

	public String getExtraParam() {
		return this.extraParam;
	}

	public void setExtraParam(String extraParam) {
		this.extraParam = extraParam;
		if(extraParam != null){
			putQueryParameter("ExtraParam", extraParam);
		}
	}

	public String getTargetSecondaryZoneId() {
		return this.targetSecondaryZoneId;
	}

	public void setTargetSecondaryZoneId(String targetSecondaryZoneId) {
		this.targetSecondaryZoneId = targetSecondaryZoneId;
		if(targetSecondaryZoneId != null){
			putQueryParameter("TargetSecondaryZoneId", targetSecondaryZoneId);
		}
	}

	public String getCouponNo() {
		return this.couponNo;
	}

	public void setCouponNo(String couponNo) {
		this.couponNo = couponNo;
		if(couponNo != null){
			putQueryParameter("CouponNo", couponNo);
		}
	}

	public String getTargetZoneId() {
		return this.targetZoneId;
	}

	public void setTargetZoneId(String targetZoneId) {
		this.targetZoneId = targetZoneId;
		if(targetZoneId != null){
			putQueryParameter("TargetZoneId", targetZoneId);
		}
	}

	public String getBusinessInfo() {
		return this.businessInfo;
	}

	public void setBusinessInfo(String businessInfo) {
		this.businessInfo = businessInfo;
		if(businessInfo != null){
			putQueryParameter("BusinessInfo", businessInfo);
		}
	}

	public String getSearchNodeClass() {
		return this.searchNodeClass;
	}

	public void setSearchNodeClass(String searchNodeClass) {
		this.searchNodeClass = searchNodeClass;
		if(searchNodeClass != null){
			putQueryParameter("SearchNodeClass", searchNodeClass);
		}
	}

	public Boolean getDryRun() {
		return this.dryRun;
	}

	public void setDryRun(Boolean dryRun) {
		this.dryRun = dryRun;
		if(dryRun != null){
			putQueryParameter("DryRun", dryRun.toString());
		}
	}

	public Long getOwnerId() {
		return this.ownerId;
	}

	public void setOwnerId(Long ownerId) {
		this.ownerId = ownerId;
		if(ownerId != null){
			putQueryParameter("OwnerId", ownerId.toString());
		}
	}

	public String getDBInstanceClass() {
		return this.dBInstanceClass;
	}

	public void setDBInstanceClass(String dBInstanceClass) {
		this.dBInstanceClass = dBInstanceClass;
		if(dBInstanceClass != null){
			putQueryParameter("DBInstanceClass", dBInstanceClass);
		}
	}

	public Long getSearchNodeCount() {
		return this.searchNodeCount;
	}

	public void setSearchNodeCount(Long searchNodeCount) {
		this.searchNodeCount = searchNodeCount;
		if(searchNodeCount != null){
			putQueryParameter("SearchNodeCount", searchNodeCount.toString());
		}
	}

	public String getTargetHiddenZoneId() {
		return this.targetHiddenZoneId;
	}

	public void setTargetHiddenZoneId(String targetHiddenZoneId) {
		this.targetHiddenZoneId = targetHiddenZoneId;
		if(targetHiddenZoneId != null){
			putQueryParameter("TargetHiddenZoneId", targetHiddenZoneId);
		}
	}

	public Boolean getAlignPrimaryZone() {
		return this.alignPrimaryZone;
	}

	public void setAlignPrimaryZone(Boolean alignPrimaryZone) {
		this.alignPrimaryZone = alignPrimaryZone;
		if(alignPrimaryZone != null){
			putQueryParameter("AlignPrimaryZone", alignPrimaryZone.toString());
		}
	}

	public String getOrderType() {
		return this.orderType;
	}

	public void setOrderType(String orderType) {
		this.orderType = orderType;
		if(orderType != null){
			putQueryParameter("OrderType", orderType);
		}
	}

	public String getClientToken() {
		return this.clientToken;
	}

	public void setClientToken(String clientToken) {
		this.clientToken = clientToken;
		if(clientToken != null){
			putQueryParameter("ClientToken", clientToken);
		}
	}

	public String getReadonlyReplicas() {
		return this.readonlyReplicas;
	}

	public void setReadonlyReplicas(String readonlyReplicas) {
		this.readonlyReplicas = readonlyReplicas;
		if(readonlyReplicas != null){
			putQueryParameter("ReadonlyReplicas", readonlyReplicas);
		}
	}

	public String getReplicationFactor() {
		return this.replicationFactor;
	}

	public void setReplicationFactor(String replicationFactor) {
		this.replicationFactor = replicationFactor;
		if(replicationFactor != null){
			putQueryParameter("ReplicationFactor", replicationFactor);
		}
	}

	public String getDeleteRoleIds() {
		return this.deleteRoleIds;
	}

	public void setDeleteRoleIds(String deleteRoleIds) {
		this.deleteRoleIds = deleteRoleIds;
		if(deleteRoleIds != null){
			putQueryParameter("DeleteRoleIds", deleteRoleIds);
		}
	}

	public String getEffectiveTime() {
		return this.effectiveTime;
	}

	public void setEffectiveTime(String effectiveTime) {
		this.effectiveTime = effectiveTime;
		if(effectiveTime != null){
			putQueryParameter("EffectiveTime", effectiveTime);
		}
	}

	public String getDBInstanceId() {
		return this.dBInstanceId;
	}

	public void setDBInstanceId(String dBInstanceId) {
		this.dBInstanceId = dBInstanceId;
		if(dBInstanceId != null){
			putQueryParameter("DBInstanceId", dBInstanceId);
		}
	}

	public Boolean getAutoPay() {
		return this.autoPay;
	}

	public void setAutoPay(Boolean autoPay) {
		this.autoPay = autoPay;
		if(autoPay != null){
			putQueryParameter("AutoPay", autoPay.toString());
		}
	}

	public String getResourceOwnerAccount() {
		return this.resourceOwnerAccount;
	}

	public void setResourceOwnerAccount(String resourceOwnerAccount) {
		this.resourceOwnerAccount = resourceOwnerAccount;
		if(resourceOwnerAccount != null){
			putQueryParameter("ResourceOwnerAccount", resourceOwnerAccount);
		}
	}

	public String getOwnerAccount() {
		return this.ownerAccount;
	}

	public void setOwnerAccount(String ownerAccount) {
		this.ownerAccount = ownerAccount;
		if(ownerAccount != null){
			putQueryParameter("OwnerAccount", ownerAccount);
		}
	}

	public Long getSearchNodeStorage() {
		return this.searchNodeStorage;
	}

	public void setSearchNodeStorage(Long searchNodeStorage) {
		this.searchNodeStorage = searchNodeStorage;
		if(searchNodeStorage != null){
			putQueryParameter("SearchNodeStorage", searchNodeStorage.toString());
		}
	}

	public String getTargetVswitchId() {
		return this.targetVswitchId;
	}

	public void setTargetVswitchId(String targetVswitchId) {
		this.targetVswitchId = targetVswitchId;
		if(targetVswitchId != null){
			putQueryParameter("TargetVswitchId", targetVswitchId);
		}
	}

	@Override
	public Class<ModifyDBInstanceSpecResponse> getResponseClass() {
		return ModifyDBInstanceSpecResponse.class;
	}

}
