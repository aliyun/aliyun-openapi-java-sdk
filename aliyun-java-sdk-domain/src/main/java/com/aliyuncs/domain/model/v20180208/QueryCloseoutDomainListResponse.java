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
import com.aliyuncs.domain.transform.v20180208.QueryCloseoutDomainListResponseUnmarshaller;
import com.aliyuncs.transform.UnmarshallerContext;

/**
 * @author auto create
 * @version 
 */
public class QueryCloseoutDomainListResponse extends AcsResponse {

	private String requestId;

	private List<CloseoutData> data;

	public String getRequestId() {
		return this.requestId;
	}

	public void setRequestId(String requestId) {
		this.requestId = requestId;
	}

	public List<CloseoutData> getData() {
		return this.data;
	}

	public void setData(List<CloseoutData> data) {
		this.data = data;
	}

	public static class CloseoutData {

		private Integer s360Weight;

		private String snatchTypeDesc;

		private Integer baiduAntiLink;

		private String expireDate;

		private Boolean isPremium;

		private Double freezeAmount;

		private Integer domainLen;

		private String productId;

		private String shortName;

		private Boolean icpStatus;

		private String seoAttributes;

		private String icpNumber;

		private Integer baiduIndex;

		private Integer baiduWeight;

		private String domainType;

		private Integer sougouAntiLink;

		private String registrar;

		private String publishTime;

		private String auctionEndTime;

		private Integer sougouWeight;

		private Double transferInPrice;

		private String domainName;

		private String regDate;

		private String partnerTypes;

		private Integer sougouIndex;

		private Integer weight;

		private Integer baiduExLink;

		private String deliveryTime;

		private Long bookRemainingSeconds;

		private String snatchNo;

		private String suffix;

		private Long auctionRemainingSeconds;

		private String extend;

		private String introduction;

		private Double price;

		private String bookedPartners;

		private String constitute;

		private String bookEndTime;

		private Long id;

		private String currencyType;

		private Boolean reserved;

		public Integer getS360Weight() {
			return this.s360Weight;
		}

		public void setS360Weight(Integer s360Weight) {
			this.s360Weight = s360Weight;
		}

		public String getSnatchTypeDesc() {
			return this.snatchTypeDesc;
		}

		public void setSnatchTypeDesc(String snatchTypeDesc) {
			this.snatchTypeDesc = snatchTypeDesc;
		}

		public Integer getBaiduAntiLink() {
			return this.baiduAntiLink;
		}

		public void setBaiduAntiLink(Integer baiduAntiLink) {
			this.baiduAntiLink = baiduAntiLink;
		}

		public String getExpireDate() {
			return this.expireDate;
		}

		public void setExpireDate(String expireDate) {
			this.expireDate = expireDate;
		}

		public Boolean getIsPremium() {
			return this.isPremium;
		}

		public void setIsPremium(Boolean isPremium) {
			this.isPremium = isPremium;
		}

		public Double getFreezeAmount() {
			return this.freezeAmount;
		}

		public void setFreezeAmount(Double freezeAmount) {
			this.freezeAmount = freezeAmount;
		}

		public Integer getDomainLen() {
			return this.domainLen;
		}

		public void setDomainLen(Integer domainLen) {
			this.domainLen = domainLen;
		}

		public String getProductId() {
			return this.productId;
		}

		public void setProductId(String productId) {
			this.productId = productId;
		}

		public String getShortName() {
			return this.shortName;
		}

		public void setShortName(String shortName) {
			this.shortName = shortName;
		}

		public Boolean getIcpStatus() {
			return this.icpStatus;
		}

		public void setIcpStatus(Boolean icpStatus) {
			this.icpStatus = icpStatus;
		}

		public String getSeoAttributes() {
			return this.seoAttributes;
		}

		public void setSeoAttributes(String seoAttributes) {
			this.seoAttributes = seoAttributes;
		}

		public String getIcpNumber() {
			return this.icpNumber;
		}

		public void setIcpNumber(String icpNumber) {
			this.icpNumber = icpNumber;
		}

		public Integer getBaiduIndex() {
			return this.baiduIndex;
		}

		public void setBaiduIndex(Integer baiduIndex) {
			this.baiduIndex = baiduIndex;
		}

		public Integer getBaiduWeight() {
			return this.baiduWeight;
		}

		public void setBaiduWeight(Integer baiduWeight) {
			this.baiduWeight = baiduWeight;
		}

		public String getDomainType() {
			return this.domainType;
		}

		public void setDomainType(String domainType) {
			this.domainType = domainType;
		}

		public Integer getSougouAntiLink() {
			return this.sougouAntiLink;
		}

		public void setSougouAntiLink(Integer sougouAntiLink) {
			this.sougouAntiLink = sougouAntiLink;
		}

		public String getRegistrar() {
			return this.registrar;
		}

		public void setRegistrar(String registrar) {
			this.registrar = registrar;
		}

		public String getPublishTime() {
			return this.publishTime;
		}

		public void setPublishTime(String publishTime) {
			this.publishTime = publishTime;
		}

		public String getAuctionEndTime() {
			return this.auctionEndTime;
		}

		public void setAuctionEndTime(String auctionEndTime) {
			this.auctionEndTime = auctionEndTime;
		}

		public Integer getSougouWeight() {
			return this.sougouWeight;
		}

		public void setSougouWeight(Integer sougouWeight) {
			this.sougouWeight = sougouWeight;
		}

		public Double getTransferInPrice() {
			return this.transferInPrice;
		}

		public void setTransferInPrice(Double transferInPrice) {
			this.transferInPrice = transferInPrice;
		}

		public String getDomainName() {
			return this.domainName;
		}

		public void setDomainName(String domainName) {
			this.domainName = domainName;
		}

		public String getRegDate() {
			return this.regDate;
		}

		public void setRegDate(String regDate) {
			this.regDate = regDate;
		}

		public String getPartnerTypes() {
			return this.partnerTypes;
		}

		public void setPartnerTypes(String partnerTypes) {
			this.partnerTypes = partnerTypes;
		}

		public Integer getSougouIndex() {
			return this.sougouIndex;
		}

		public void setSougouIndex(Integer sougouIndex) {
			this.sougouIndex = sougouIndex;
		}

		public Integer getWeight() {
			return this.weight;
		}

		public void setWeight(Integer weight) {
			this.weight = weight;
		}

		public Integer getBaiduExLink() {
			return this.baiduExLink;
		}

		public void setBaiduExLink(Integer baiduExLink) {
			this.baiduExLink = baiduExLink;
		}

		public String getDeliveryTime() {
			return this.deliveryTime;
		}

		public void setDeliveryTime(String deliveryTime) {
			this.deliveryTime = deliveryTime;
		}

		public Long getBookRemainingSeconds() {
			return this.bookRemainingSeconds;
		}

		public void setBookRemainingSeconds(Long bookRemainingSeconds) {
			this.bookRemainingSeconds = bookRemainingSeconds;
		}

		public String getSnatchNo() {
			return this.snatchNo;
		}

		public void setSnatchNo(String snatchNo) {
			this.snatchNo = snatchNo;
		}

		public String getSuffix() {
			return this.suffix;
		}

		public void setSuffix(String suffix) {
			this.suffix = suffix;
		}

		public Long getAuctionRemainingSeconds() {
			return this.auctionRemainingSeconds;
		}

		public void setAuctionRemainingSeconds(Long auctionRemainingSeconds) {
			this.auctionRemainingSeconds = auctionRemainingSeconds;
		}

		public String getExtend() {
			return this.extend;
		}

		public void setExtend(String extend) {
			this.extend = extend;
		}

		public String getIntroduction() {
			return this.introduction;
		}

		public void setIntroduction(String introduction) {
			this.introduction = introduction;
		}

		public Double getPrice() {
			return this.price;
		}

		public void setPrice(Double price) {
			this.price = price;
		}

		public String getBookedPartners() {
			return this.bookedPartners;
		}

		public void setBookedPartners(String bookedPartners) {
			this.bookedPartners = bookedPartners;
		}

		public String getConstitute() {
			return this.constitute;
		}

		public void setConstitute(String constitute) {
			this.constitute = constitute;
		}

		public String getBookEndTime() {
			return this.bookEndTime;
		}

		public void setBookEndTime(String bookEndTime) {
			this.bookEndTime = bookEndTime;
		}

		public Long getId() {
			return this.id;
		}

		public void setId(Long id) {
			this.id = id;
		}

		public String getCurrencyType() {
			return this.currencyType;
		}

		public void setCurrencyType(String currencyType) {
			this.currencyType = currencyType;
		}

		public Boolean getReserved() {
			return this.reserved;
		}

		public void setReserved(Boolean reserved) {
			this.reserved = reserved;
		}
	}

	@Override
	public QueryCloseoutDomainListResponse getInstance(UnmarshallerContext context) {
		return	QueryCloseoutDomainListResponseUnmarshaller.unmarshall(this, context);
	}

	@Override
	public boolean checkShowJsonItemName() {
		return false;
	}
}
