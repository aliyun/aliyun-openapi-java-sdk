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
public class ModifyNodeSpecRequest extends RpcAcsRequest<ModifyNodeSpecResponse> {
	   

	private Long resourceOwnerId;

	private String clientToken;

	private Integer readonlyReplicas;

	private String targetSecondaryZoneId;

	private String couponNo;

	private String nodeClass;

	private String targetZoneId;

	private String effectiveTime;

	private String dBInstanceId;

	private String switchTime;

	private String nodeId;

	private String businessInfo;

	private Boolean dryRun;

	private Boolean autoPay;

	private String fromApp;

	private String resourceOwnerAccount;

	private Integer nodeStorage;

	private String ownerAccount;

	private String targetVswitchId;

	private Long ownerId;

	private String targetHiddenZoneId;

	private Boolean alignPrimaryZone;

	private String orderType;
	public ModifyNodeSpecRequest() {
		super("Dds", "2015-12-01", "ModifyNodeSpec", "dds");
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

	public String getClientToken() {
		return this.clientToken;
	}

	public void setClientToken(String clientToken) {
		this.clientToken = clientToken;
		if(clientToken != null){
			putQueryParameter("ClientToken", clientToken);
		}
	}

	public Integer getReadonlyReplicas() {
		return this.readonlyReplicas;
	}

	public void setReadonlyReplicas(Integer readonlyReplicas) {
		this.readonlyReplicas = readonlyReplicas;
		if(readonlyReplicas != null){
			putQueryParameter("ReadonlyReplicas", readonlyReplicas.toString());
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

	public String getNodeClass() {
		return this.nodeClass;
	}

	public void setNodeClass(String nodeClass) {
		this.nodeClass = nodeClass;
		if(nodeClass != null){
			putQueryParameter("NodeClass", nodeClass);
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

	public String getSwitchTime() {
		return this.switchTime;
	}

	public void setSwitchTime(String switchTime) {
		this.switchTime = switchTime;
		if(switchTime != null){
			putQueryParameter("SwitchTime", switchTime);
		}
	}

	public String getNodeId() {
		return this.nodeId;
	}

	public void setNodeId(String nodeId) {
		this.nodeId = nodeId;
		if(nodeId != null){
			putQueryParameter("NodeId", nodeId);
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

	public Boolean getDryRun() {
		return this.dryRun;
	}

	public void setDryRun(Boolean dryRun) {
		this.dryRun = dryRun;
		if(dryRun != null){
			putQueryParameter("DryRun", dryRun.toString());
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

	public String getFromApp() {
		return this.fromApp;
	}

	public void setFromApp(String fromApp) {
		this.fromApp = fromApp;
		if(fromApp != null){
			putQueryParameter("FromApp", fromApp);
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

	public Integer getNodeStorage() {
		return this.nodeStorage;
	}

	public void setNodeStorage(Integer nodeStorage) {
		this.nodeStorage = nodeStorage;
		if(nodeStorage != null){
			putQueryParameter("NodeStorage", nodeStorage.toString());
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

	public String getTargetVswitchId() {
		return this.targetVswitchId;
	}

	public void setTargetVswitchId(String targetVswitchId) {
		this.targetVswitchId = targetVswitchId;
		if(targetVswitchId != null){
			putQueryParameter("TargetVswitchId", targetVswitchId);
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

	@Override
	public Class<ModifyNodeSpecResponse> getResponseClass() {
		return ModifyNodeSpecResponse.class;
	}

}
