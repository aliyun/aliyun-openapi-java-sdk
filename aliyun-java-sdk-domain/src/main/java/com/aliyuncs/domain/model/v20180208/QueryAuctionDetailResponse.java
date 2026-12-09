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

import com.aliyuncs.AcsResponse;
import com.aliyuncs.domain.transform.v20180208.QueryAuctionDetailResponseUnmarshaller;
import com.aliyuncs.transform.UnmarshallerContext;

/**
 * @author auto create
 * @version 
 */
public class QueryAuctionDetailResponse extends AcsResponse {

	private String status;

	private String partnerType;

	private Float transferInPrice;

	private String payStatus;

	private String requestId;

	private String domainName;

	private String highBidder;

	private String failCode;

	private Float yourCurrentBid;

	private Long deliveryTime;

	private Float payPrice;

	private Float highBid;

	private String domainType;

	private String bookedPartner;

	private String currency;

	private Float reservePrice;

	private Boolean reserveMet;

	private String produceStatus;

	private Float nextValidBid;

	private Long auctionEndTime;

	private Long bookEndTime;

	private Long payEndTime;

	private Float yourMaxBid;

	private String auctionId;

	public String getStatus() {
		return this.status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getPartnerType() {
		return this.partnerType;
	}

	public void setPartnerType(String partnerType) {
		this.partnerType = partnerType;
	}

	public Float getTransferInPrice() {
		return this.transferInPrice;
	}

	public void setTransferInPrice(Float transferInPrice) {
		this.transferInPrice = transferInPrice;
	}

	public String getPayStatus() {
		return this.payStatus;
	}

	public void setPayStatus(String payStatus) {
		this.payStatus = payStatus;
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

	public String getHighBidder() {
		return this.highBidder;
	}

	public void setHighBidder(String highBidder) {
		this.highBidder = highBidder;
	}

	public String getFailCode() {
		return this.failCode;
	}

	public void setFailCode(String failCode) {
		this.failCode = failCode;
	}

	public Float getYourCurrentBid() {
		return this.yourCurrentBid;
	}

	public void setYourCurrentBid(Float yourCurrentBid) {
		this.yourCurrentBid = yourCurrentBid;
	}

	public Long getDeliveryTime() {
		return this.deliveryTime;
	}

	public void setDeliveryTime(Long deliveryTime) {
		this.deliveryTime = deliveryTime;
	}

	public Float getPayPrice() {
		return this.payPrice;
	}

	public void setPayPrice(Float payPrice) {
		this.payPrice = payPrice;
	}

	public Float getHighBid() {
		return this.highBid;
	}

	public void setHighBid(Float highBid) {
		this.highBid = highBid;
	}

	public String getDomainType() {
		return this.domainType;
	}

	public void setDomainType(String domainType) {
		this.domainType = domainType;
	}

	public String getBookedPartner() {
		return this.bookedPartner;
	}

	public void setBookedPartner(String bookedPartner) {
		this.bookedPartner = bookedPartner;
	}

	public String getCurrency() {
		return this.currency;
	}

	public void setCurrency(String currency) {
		this.currency = currency;
	}

	public Float getReservePrice() {
		return this.reservePrice;
	}

	public void setReservePrice(Float reservePrice) {
		this.reservePrice = reservePrice;
	}

	public Boolean getReserveMet() {
		return this.reserveMet;
	}

	public void setReserveMet(Boolean reserveMet) {
		this.reserveMet = reserveMet;
	}

	public String getProduceStatus() {
		return this.produceStatus;
	}

	public void setProduceStatus(String produceStatus) {
		this.produceStatus = produceStatus;
	}

	public Float getNextValidBid() {
		return this.nextValidBid;
	}

	public void setNextValidBid(Float nextValidBid) {
		this.nextValidBid = nextValidBid;
	}

	public Long getAuctionEndTime() {
		return this.auctionEndTime;
	}

	public void setAuctionEndTime(Long auctionEndTime) {
		this.auctionEndTime = auctionEndTime;
	}

	public Long getBookEndTime() {
		return this.bookEndTime;
	}

	public void setBookEndTime(Long bookEndTime) {
		this.bookEndTime = bookEndTime;
	}

	public Long getPayEndTime() {
		return this.payEndTime;
	}

	public void setPayEndTime(Long payEndTime) {
		this.payEndTime = payEndTime;
	}

	public Float getYourMaxBid() {
		return this.yourMaxBid;
	}

	public void setYourMaxBid(Float yourMaxBid) {
		this.yourMaxBid = yourMaxBid;
	}

	public String getAuctionId() {
		return this.auctionId;
	}

	public void setAuctionId(String auctionId) {
		this.auctionId = auctionId;
	}

	@Override
	public QueryAuctionDetailResponse getInstance(UnmarshallerContext context) {
		return	QueryAuctionDetailResponseUnmarshaller.unmarshall(this, context);
	}

	@Override
	public boolean checkShowJsonItemName() {
		return false;
	}
}
