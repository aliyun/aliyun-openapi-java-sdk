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

package com.aliyuncs.promotion.transform.v20161220;

import com.aliyuncs.promotion.model.v20161220.ClaimCodeResponse;
import com.aliyuncs.transform.UnmarshallerContext;


public class ClaimCodeResponseUnmarshaller {

	public static ClaimCodeResponse unmarshall(ClaimCodeResponse claimCodeResponse, UnmarshallerContext _ctx) {
		
		claimCodeResponse.setMsg(_ctx.stringValue("ClaimCodeResponse.msg"));
		claimCodeResponse.setCode(_ctx.stringValue("ClaimCodeResponse.code"));
		claimCodeResponse.setRestrictSingleUser(_ctx.integerValue("ClaimCodeResponse.restrictSingleUser"));
		claimCodeResponse.setEffectiveTime(_ctx.stringValue("ClaimCodeResponse.effectiveTime"));
		claimCodeResponse.setPromotionCode(_ctx.stringValue("ClaimCodeResponse.promotionCode"));
		claimCodeResponse.setOwnerId(_ctx.longValue("ClaimCodeResponse.ownerId"));
		claimCodeResponse.setRestrictAllUser(_ctx.integerValue("ClaimCodeResponse.restrictAllUser"));
		claimCodeResponse.setActivityCode(_ctx.stringValue("ClaimCodeResponse.activityCode"));
		claimCodeResponse.setOwnerHid(_ctx.longValue("ClaimCodeResponse.ownerHid"));
		claimCodeResponse.setExpireTime(_ctx.stringValue("ClaimCodeResponse.expireTime"));
		claimCodeResponse.setSuitableCrow(_ctx.integerValue("ClaimCodeResponse.suitableCrow"));
		claimCodeResponse.setNiche(_ctx.integerValue("ClaimCodeResponse.niche"));
		claimCodeResponse.setId(_ctx.integerValue("ClaimCodeResponse.id"));
	 
	 	return claimCodeResponse;
	}
}