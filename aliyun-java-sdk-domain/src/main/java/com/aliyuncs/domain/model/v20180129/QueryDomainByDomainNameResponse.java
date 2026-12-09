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

package com.aliyuncs.domain.model.v20180129;

import java.util.List;
import com.aliyuncs.AcsResponse;
import com.aliyuncs.domain.transform.v20180129.QueryDomainByDomainNameResponseUnmarshaller;
import com.aliyuncs.transform.UnmarshallerContext;

/**
 * @author auto create
 * @version 
 */
public class QueryDomainByDomainNameResponse extends AcsResponse {

	private String email;

	private String registrationDate;

	private Long registrationDateLong;

	private String resourceGroupId;

	private String cnnicPrivacyServiceStatus;

	private String privacyServiceStatus;

	private String realNameStatus;

	private String domainNameVerificationStatus;

	private Boolean premium;

	private String remark;

	private Long expirationDateLong;

	private String domainType;

	private String domainGroupName;

	private String transferOutStatus;

	private String registrar;

	private String zhRegistrantOrganization;

	private Boolean emailVerificationClientHold;

	private Integer emailVerificationStatus;

	private String registrantOrganization;

	private String transferProhibitionLock;

	private Boolean domainNameProxyService;

	private String registrantType;

	private String registrantUpdatingStatus;

	private Integer expirationCurrDateDiff;

	private String requestId;

	private String domainName;

	private String instanceId;

	private Long domainGroupId;

	private String zhRegistrantName;

	private String expirationDateStatus;

	private String expirationDate;

	private String registrantName;

	private String userId;

	private String updateProhibitionLock;

	private String domainStatus;

	private List<TagItem> tag;

	private List<String> dnsList;

	public String getEmail() {
		return this.email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getRegistrationDate() {
		return this.registrationDate;
	}

	public void setRegistrationDate(String registrationDate) {
		this.registrationDate = registrationDate;
	}

	public Long getRegistrationDateLong() {
		return this.registrationDateLong;
	}

	public void setRegistrationDateLong(Long registrationDateLong) {
		this.registrationDateLong = registrationDateLong;
	}

	public String getResourceGroupId() {
		return this.resourceGroupId;
	}

	public void setResourceGroupId(String resourceGroupId) {
		this.resourceGroupId = resourceGroupId;
	}

	public String getCnnicPrivacyServiceStatus() {
		return this.cnnicPrivacyServiceStatus;
	}

	public void setCnnicPrivacyServiceStatus(String cnnicPrivacyServiceStatus) {
		this.cnnicPrivacyServiceStatus = cnnicPrivacyServiceStatus;
	}

	public String getPrivacyServiceStatus() {
		return this.privacyServiceStatus;
	}

	public void setPrivacyServiceStatus(String privacyServiceStatus) {
		this.privacyServiceStatus = privacyServiceStatus;
	}

	public String getRealNameStatus() {
		return this.realNameStatus;
	}

	public void setRealNameStatus(String realNameStatus) {
		this.realNameStatus = realNameStatus;
	}

	public String getDomainNameVerificationStatus() {
		return this.domainNameVerificationStatus;
	}

	public void setDomainNameVerificationStatus(String domainNameVerificationStatus) {
		this.domainNameVerificationStatus = domainNameVerificationStatus;
	}

	public Boolean getPremium() {
		return this.premium;
	}

	public void setPremium(Boolean premium) {
		this.premium = premium;
	}

	public String getRemark() {
		return this.remark;
	}

	public void setRemark(String remark) {
		this.remark = remark;
	}

	public Long getExpirationDateLong() {
		return this.expirationDateLong;
	}

	public void setExpirationDateLong(Long expirationDateLong) {
		this.expirationDateLong = expirationDateLong;
	}

	public String getDomainType() {
		return this.domainType;
	}

	public void setDomainType(String domainType) {
		this.domainType = domainType;
	}

	public String getDomainGroupName() {
		return this.domainGroupName;
	}

	public void setDomainGroupName(String domainGroupName) {
		this.domainGroupName = domainGroupName;
	}

	public String getTransferOutStatus() {
		return this.transferOutStatus;
	}

	public void setTransferOutStatus(String transferOutStatus) {
		this.transferOutStatus = transferOutStatus;
	}

	public String getRegistrar() {
		return this.registrar;
	}

	public void setRegistrar(String registrar) {
		this.registrar = registrar;
	}

	public String getZhRegistrantOrganization() {
		return this.zhRegistrantOrganization;
	}

	public void setZhRegistrantOrganization(String zhRegistrantOrganization) {
		this.zhRegistrantOrganization = zhRegistrantOrganization;
	}

	public Boolean getEmailVerificationClientHold() {
		return this.emailVerificationClientHold;
	}

	public void setEmailVerificationClientHold(Boolean emailVerificationClientHold) {
		this.emailVerificationClientHold = emailVerificationClientHold;
	}

	public Integer getEmailVerificationStatus() {
		return this.emailVerificationStatus;
	}

	public void setEmailVerificationStatus(Integer emailVerificationStatus) {
		this.emailVerificationStatus = emailVerificationStatus;
	}

	public String getRegistrantOrganization() {
		return this.registrantOrganization;
	}

	public void setRegistrantOrganization(String registrantOrganization) {
		this.registrantOrganization = registrantOrganization;
	}

	public String getTransferProhibitionLock() {
		return this.transferProhibitionLock;
	}

	public void setTransferProhibitionLock(String transferProhibitionLock) {
		this.transferProhibitionLock = transferProhibitionLock;
	}

	public Boolean getDomainNameProxyService() {
		return this.domainNameProxyService;
	}

	public void setDomainNameProxyService(Boolean domainNameProxyService) {
		this.domainNameProxyService = domainNameProxyService;
	}

	public String getRegistrantType() {
		return this.registrantType;
	}

	public void setRegistrantType(String registrantType) {
		this.registrantType = registrantType;
	}

	public String getRegistrantUpdatingStatus() {
		return this.registrantUpdatingStatus;
	}

	public void setRegistrantUpdatingStatus(String registrantUpdatingStatus) {
		this.registrantUpdatingStatus = registrantUpdatingStatus;
	}

	public Integer getExpirationCurrDateDiff() {
		return this.expirationCurrDateDiff;
	}

	public void setExpirationCurrDateDiff(Integer expirationCurrDateDiff) {
		this.expirationCurrDateDiff = expirationCurrDateDiff;
	}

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

	public String getInstanceId() {
		return this.instanceId;
	}

	public void setInstanceId(String instanceId) {
		this.instanceId = instanceId;
	}

	public Long getDomainGroupId() {
		return this.domainGroupId;
	}

	public void setDomainGroupId(Long domainGroupId) {
		this.domainGroupId = domainGroupId;
	}

	public String getZhRegistrantName() {
		return this.zhRegistrantName;
	}

	public void setZhRegistrantName(String zhRegistrantName) {
		this.zhRegistrantName = zhRegistrantName;
	}

	public String getExpirationDateStatus() {
		return this.expirationDateStatus;
	}

	public void setExpirationDateStatus(String expirationDateStatus) {
		this.expirationDateStatus = expirationDateStatus;
	}

	public String getExpirationDate() {
		return this.expirationDate;
	}

	public void setExpirationDate(String expirationDate) {
		this.expirationDate = expirationDate;
	}

	public String getRegistrantName() {
		return this.registrantName;
	}

	public void setRegistrantName(String registrantName) {
		this.registrantName = registrantName;
	}

	public String getUserId() {
		return this.userId;
	}

	public void setUserId(String userId) {
		this.userId = userId;
	}

	public String getUpdateProhibitionLock() {
		return this.updateProhibitionLock;
	}

	public void setUpdateProhibitionLock(String updateProhibitionLock) {
		this.updateProhibitionLock = updateProhibitionLock;
	}

	public String getDomainStatus() {
		return this.domainStatus;
	}

	public void setDomainStatus(String domainStatus) {
		this.domainStatus = domainStatus;
	}

	public List<TagItem> getTag() {
		return this.tag;
	}

	public void setTag(List<TagItem> tag) {
		this.tag = tag;
	}

	public List<String> getDnsList() {
		return this.dnsList;
	}

	public void setDnsList(List<String> dnsList) {
		this.dnsList = dnsList;
	}

	public static class TagItem {

		private String vaue;

		private String key;

		public String getVaue() {
			return this.vaue;
		}

		public void setVaue(String vaue) {
			this.vaue = vaue;
		}

		public String getKey() {
			return this.key;
		}

		public void setKey(String key) {
			this.key = key;
		}
	}

	@Override
	public QueryDomainByDomainNameResponse getInstance(UnmarshallerContext context) {
		return	QueryDomainByDomainNameResponseUnmarshaller.unmarshall(this, context);
	}
}
