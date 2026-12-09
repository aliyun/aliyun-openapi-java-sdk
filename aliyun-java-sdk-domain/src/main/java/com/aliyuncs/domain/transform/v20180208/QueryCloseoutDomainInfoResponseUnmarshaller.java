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

package com.aliyuncs.domain.transform.v20180208;

import com.aliyuncs.domain.model.v20180208.QueryCloseoutDomainInfoResponse;
import com.aliyuncs.domain.model.v20180208.QueryCloseoutDomainInfoResponse.Module;
import com.aliyuncs.transform.UnmarshallerContext;


public class QueryCloseoutDomainInfoResponseUnmarshaller {

	public static QueryCloseoutDomainInfoResponse unmarshall(QueryCloseoutDomainInfoResponse queryCloseoutDomainInfoResponse, UnmarshallerContext _ctx) {
		
		queryCloseoutDomainInfoResponse.setRequestId(_ctx.stringValue("QueryCloseoutDomainInfoResponse.RequestId"));

		Module module = new Module();
		module.setS360Weight(_ctx.integerValue("QueryCloseoutDomainInfoResponse.Module.S360Weight"));
		module.setSnatchTypeDesc(_ctx.stringValue("QueryCloseoutDomainInfoResponse.Module.SnatchTypeDesc"));
		module.setExpireDate(_ctx.stringValue("QueryCloseoutDomainInfoResponse.Module.ExpireDate"));
		module.setBaiduAntiLink(_ctx.integerValue("QueryCloseoutDomainInfoResponse.Module.BaiduAntiLink"));
		module.setIsPremium(_ctx.booleanValue("QueryCloseoutDomainInfoResponse.Module.IsPremium"));
		module.setFreezeAmount(_ctx.doubleValue("QueryCloseoutDomainInfoResponse.Module.FreezeAmount"));
		module.setDomainLen(_ctx.integerValue("QueryCloseoutDomainInfoResponse.Module.DomainLen"));
		module.setShortName(_ctx.stringValue("QueryCloseoutDomainInfoResponse.Module.ShortName"));
		module.setProductId(_ctx.stringValue("QueryCloseoutDomainInfoResponse.Module.ProductId"));
		module.setIcpStatus(_ctx.booleanValue("QueryCloseoutDomainInfoResponse.Module.IcpStatus"));
		module.setSeoAttributes(_ctx.stringValue("QueryCloseoutDomainInfoResponse.Module.SeoAttributes"));
		module.setIcpNumber(_ctx.stringValue("QueryCloseoutDomainInfoResponse.Module.IcpNumber"));
		module.setBaiduIndex(_ctx.integerValue("QueryCloseoutDomainInfoResponse.Module.BaiduIndex"));
		module.setDomainType(_ctx.stringValue("QueryCloseoutDomainInfoResponse.Module.DomainType"));
		module.setSougouAntiLink(_ctx.integerValue("QueryCloseoutDomainInfoResponse.Module.SougouAntiLink"));
		module.setBaiduWeight(_ctx.integerValue("QueryCloseoutDomainInfoResponse.Module.BaiduWeight"));
		module.setRegistrar(_ctx.stringValue("QueryCloseoutDomainInfoResponse.Module.Registrar"));
		module.setPublishTime(_ctx.stringValue("QueryCloseoutDomainInfoResponse.Module.PublishTime"));
		module.setAuctionEndTime(_ctx.stringValue("QueryCloseoutDomainInfoResponse.Module.AuctionEndTime"));
		module.setSougouWeight(_ctx.integerValue("QueryCloseoutDomainInfoResponse.Module.SougouWeight"));
		module.setTransferInPrice(_ctx.doubleValue("QueryCloseoutDomainInfoResponse.Module.TransferInPrice"));
		module.setDomainName(_ctx.stringValue("QueryCloseoutDomainInfoResponse.Module.DomainName"));
		module.setRegDate(_ctx.stringValue("QueryCloseoutDomainInfoResponse.Module.RegDate"));
		module.setPartnerTypes(_ctx.stringValue("QueryCloseoutDomainInfoResponse.Module.PartnerTypes"));
		module.setWeight(_ctx.integerValue("QueryCloseoutDomainInfoResponse.Module.Weight"));
		module.setSougouIndex(_ctx.integerValue("QueryCloseoutDomainInfoResponse.Module.SougouIndex"));
		module.setBaiduExLink(_ctx.integerValue("QueryCloseoutDomainInfoResponse.Module.BaiduExLink"));
		module.setDeliveryTime(_ctx.stringValue("QueryCloseoutDomainInfoResponse.Module.DeliveryTime"));
		module.setSnatchNo(_ctx.stringValue("QueryCloseoutDomainInfoResponse.Module.SnatchNo"));
		module.setBookRemainingSeconds(_ctx.longValue("QueryCloseoutDomainInfoResponse.Module.BookRemainingSeconds"));
		module.setSuffix(_ctx.stringValue("QueryCloseoutDomainInfoResponse.Module.Suffix"));
		module.setAuctionRemainingSeconds(_ctx.longValue("QueryCloseoutDomainInfoResponse.Module.AuctionRemainingSeconds"));
		module.setPrice(_ctx.doubleValue("QueryCloseoutDomainInfoResponse.Module.Price"));
		module.setExtend(_ctx.stringValue("QueryCloseoutDomainInfoResponse.Module.Extend"));
		module.setIntroduction(_ctx.stringValue("QueryCloseoutDomainInfoResponse.Module.Introduction"));
		module.setConstitute(_ctx.stringValue("QueryCloseoutDomainInfoResponse.Module.Constitute"));
		module.setBookedPartners(_ctx.stringValue("QueryCloseoutDomainInfoResponse.Module.BookedPartners"));
		module.setBookEndTime(_ctx.stringValue("QueryCloseoutDomainInfoResponse.Module.BookEndTime"));
		module.setCurrencyType(_ctx.stringValue("QueryCloseoutDomainInfoResponse.Module.CurrencyType"));
		module.setReserved(_ctx.booleanValue("QueryCloseoutDomainInfoResponse.Module.Reserved"));
		queryCloseoutDomainInfoResponse.setModule(module);
	 
	 	return queryCloseoutDomainInfoResponse;
	}
}