package com.nercita.framework.web.controller;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.nercita.common.utils.DateUtils;
import com.nercita.common.utils.StringUtils;
import com.nercita.common.utils.security.ShiroUtils;
import com.nercita.framework.shiro.service.LoginService;
import com.nercita.framework.web.domain.AjaxResult;
import com.nercita.framework.web.page.PageDomain;
import com.nercita.framework.web.page.TableDataInfo;
import com.nercita.framework.web.page.TableSupport;
import com.nercita.platform.domain.system.SystemAccount;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.InitBinder;

import javax.servlet.http.HttpServletRequest;
import java.beans.PropertyEditorSupport;
import java.util.*;

/**
 * web层通用数据处理
 *
 * @author wangll
 */
public class BaseController {

    @Autowired
    LoginService loginService;
    @Autowired
    HttpServletRequest request;

    protected Map<String, Object> resultMap = new LinkedHashMap<String, Object>();

    /**
     * 将前台传递过来的日期格式的字符串，自动转化为Date类型
     */
    @InitBinder
    public void initBinder(WebDataBinder binder) {
        // Date 类型转换
        binder.registerCustomEditor(Date.class, new PropertyEditorSupport() {
            @Override
            public void setAsText(String text) {
                setValue(DateUtils.parseDate(text));
            }
        });
    }

    /**
     * 设置请求分页数据
     */
    protected void startPage() {
        PageDomain pageDomain = TableSupport.buildPageRequest();
        Integer pageNum = pageDomain.getPageNum();
        Integer pageSize = pageDomain.getPageSize();
        if (StringUtils.isNotNull(pageNum) && StringUtils.isNotNull(pageSize)) {
            String orderBy = pageDomain.getOrderBy();
            PageHelper.startPage(pageNum, pageSize, orderBy);
        }
    }

    /**
     * 响应请求分页数据
     */
    @SuppressWarnings({"rawtypes", "unchecked"})
    protected TableDataInfo getDataTable(List<?> list) {
        TableDataInfo rspData = new TableDataInfo();
        rspData.setCode(0);
        rspData.setRows(list);
        rspData.setTotal(new PageInfo(list).getTotal());
        return rspData;
    }

    /**
     * 响应返回结果
     *
     * @param rows 影响行数
     * @return 操作结果
     */
    protected AjaxResult toAjax(int rows) {
        return rows > 0 ? success() : error();
    }

    /**
     * 返回成功
     */
    protected AjaxResult success() {
        return AjaxResult.success();
    }

    /**
     * 返回失败消息
     */
    protected AjaxResult error() {
        return AjaxResult.error();
    }

    /**
     * 返回成功消息
     */
    protected AjaxResult success(String message) {
        return AjaxResult.success(message);
    }

    /**
     * 返回失败消息
     */
    protected AjaxResult error(String message) {
        return AjaxResult.error(message);
    }

    /**
     * 返回错误码消息
     */
    protected AjaxResult error(int code, String message) {
        return AjaxResult.error(code, message);
    }

    /**
     * 页面跳转
     */
    protected String redirect(String url) {
        return StringUtils.format("redirect:{}", url);
    }

    /**
     * 获取登录用户实体
     *
     * @return
     */
    protected SystemAccount getSysUser() {
        return ShiroUtils.getSysUser();
    }

    /**
     * 赋值登录用户实体
     *
     * @param user
     */
    protected void setSysUser(SystemAccount user) {
        ShiroUtils.setSysUser(user);
    }

    /**
     * 获取登录用户编号
     *
     * @return
     */
    protected Long getUserId() {
        return getSysUser().getId();
    }

    /**
     * 获取登录名称
     *
     * @return
     */
    protected String getLoginName() {
        return getSysUser().getUsername();
    }

    /**
     * 获取用户角色唯一标识key
     *
     * @return
     */
    protected String getUserRoleKey() {
        return ShiroUtils.getSysUser().getRole()+"";
    }

    /**
     * 从页面获取表单值-公共方法
     */
    protected void getParameterMap(Map<String, Object> map) {
        //其他参数
        Enumeration pNames = request.getParameterNames();
        while (pNames.hasMoreElements()) {
            String propName = (String) pNames.nextElement();
            String value = request.getParameter(propName);
            value = value == null || "".equals(value.trim()) ? null : value.trim();
            if ((value != null) && (value.trim().length() > 0)) {
                map.put(propName, value);
            }
        }
    }

    protected Map<String, String[]> getTypeMap() {
        Map<String, String[]> map = new HashMap();
        map.put("蔬菜", new String[]{"番茄", "姜", "甘蓝", "圆生菜", "香芹", "莴苣", "散菠菜", "红菜苔", "杭椒", "条形辣椒干（小米椒）", "条形辣椒干（二荆条）", "龙椒", "豆角王", "大扃豆角", "豌豆尖", "长白萝卜", "青萝卜", "红圆椒", "青圆椒", "山东大葱", "铁杆山药", "干黄花菜", "紫园茄", "长茄", "豌豆", "丝瓜", "柿子椒", "西芹", "生姜", "黄瓜", "苦瓜", "白萝卜", "冬瓜", "土豆", "茼蒿", "大葱", "蒜苔", "芹菜", "豆角", "胡萝卜", "菜花", "茄子", "香菜", "西葫芦", "香菇", "南瓜", "红尖椒", "金针菇", "小葱", "平菇", "红萝卜", "豇豆", "红椒", "韭菜", "大蒜", "莴笋", "茭白", "空心菜", "毛豆", "绿豆芽", "山药", "瓠子", "菠菜", "荷兰豆"});
        map.put("瓜果", new String[]{"早春红玉瓜", "柚子", "油桃", "樱桃", "椰子", "雪花梨", "新奇士橙", "小凤西瓜", "香蕉", "西瓜", "无籽西瓜", "无核白葡萄", "网纹瓜", "甜瓜", "桃子", "水晶富士", "圣女果", "山竹", "沙糖桔", "麒麟西瓜", "葡萄干(通货)", "苹果（红富士一级）", "苹果", "木瓜", "猕猴桃", "玫瑰香葡萄", "芒果", "洛川苹果", "龙眼(桂圆)", "榴莲", "荔枝(妃子笑)", "荔枝", "梨", "库尔勒香梨", "巨峰葡萄", "进口香蕉", "进口脐橙", "进口桂圆", "火龙果", "红星苹果", "红香蕉苹果", "红富士苹果", "核桃", "国光苹果", "甘蔗", "草莓", "菠萝"});
        map.put("粮油棉糖", new String[]{"白面粉", "糯米", "玉米末", "甜玉米", "小米面", "玉米面", "黄米", "高粱米", "玉米粉", "小麦 ", "小米", "玉米", "绿豆", "粳米", "花生", "黄豆(大豆)", "红高粱", "花生仁", "东北珍珠米(袋)", "谷子", "标准面粉", "菜籽油（散）", "东北大米", "七河源大米", "普通大米", "东北富士光长粒香米", "桶装菜籽油（金龙鱼）", "桶装豆油（金龙鱼）", "桶装花生油（鲁花）", "福临门小磨香油100ml", "古船富强粉25kg", "金龙鱼第二代食用调和油（5升装)", "杂交米", "香满园面粉10kg", "小黑豆", "硬白麦", "白谷子", "多力菜籽油5l", "多力葵花菜籽油5l", "多力葵花籽油", "福临门大豆油", "福临门葵花籽油", "福临门天然谷物调和油", "古船富强粉", "金龙鱼菜籽油", "金龙鱼大豆色拉油5l", "金龙鱼大豆油（5升装）", "金龙鱼第二代食用调和油", "金龙鱼花生油", "金龙鱼精炼一级菜籽油", "金龙鱼生态稻米", "鲁花", "鲁花花生油5l", "鲁花压榨一级花生油", "绿宝色拉油"});
        map.put("副食品", new String[]{"猪爪", "猪肉后臀尖", "猪肉", "猪后肘", "猪后尖", "猪耳朵", "猪肚", "猪棒骨", "伊利纯牛奶", "羊腰子", "羊蝎子", "羊腿肉", "羊肉片", "羊肉", "羊前腿", "羊排", "羊后腿", "鲜牛肉", "腿肉", "腔骨", "前肘", "前臀尖", "前腿肉", "排骨", "牛腩", "牛肚", "牛百叶", "驴肉", "驴皮", "精肥牛", "鸡腿", "鸡肉", "鸡架", "鸡翅", "鸡脖子", "黑百叶", "肥牛", "大骨头", "大肠", "翅尖", "肠", "柴鸡蛋"});
        map.put("水产品", new String[]{"黑鱼", "带鱼", "武昌鱼", "大黄花鱼", "活鲫鱼", "养殖鲶鱼", "活草鱼", "花鲢活鱼", "野生甲鱼", "活鲤鱼", "蟹", "梭子蟹", "鲈鱼", "蛏子", "扇贝", "鲤鱼", "草鱼", "雪鱼", "小平鱼", "带鱼(冻)", "活虾", "牡蛎", "鲳鱼", "大头鱼", "基围虾", "海带", "北极虾", "多宝鱼", "海肠子", "青鱼", "八爪鱼", "海白虾", "公河蟹>200g", "白鲢活鱼", "白鲢鱼", "小龙虾", "石斑鱼", "罗非鱼", "小黄花鱼", "虾", "鳝鱼"});
        map.put("畜禽", new String[]{"白条猪", "羊肉(整)", "整牛", "白条猪(瘦)", "麻鸭苗", "白鹅苗", "肉鸡", "肉马", "生猪", "白条羊", "公鸡", "鸽子", "活鸭", "整羊", "肉牛", "土杂白条猪", "土杂毛猪", "鸭子", "鸡", "柴鸡", "蛋鸡", "二黄鸡", "土鸡", "瘦肉型白条猪", "瘦肉型毛猪", "瘦肉型仔猪", "山羊", "三黄鸡", "猪", "仔猪", "绵羊", "肉羊", "鸡苗", "鹅", "白条鸡", "乌鸡"});
        map.put("其他", new String[]{"冰草", "蒙古冰草", "苜蓿草", "山羊毛", "寒羊毛", "山羊绒", "紫羊毛", "正气", "麻付", "德利米克", "百利星", "育肥猪料", "油条子", "棕叶", "头孢冰针", "鱼粉", "樱西", "大带子", "金玉环", "烤夫", "富士", "龙头考"});
        map.put("茶", new String[]{"大红袍","黑茶", "白茶", "毛尖","龙井","碧螺春","太平猴魁"});
        return map;
    }
}
