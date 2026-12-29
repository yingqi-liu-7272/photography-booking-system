import VueRouter from 'vue-router'
//引入组件
import Index from '../pages'
import Home from '../pages/home/home'
import Login from '../pages/login/login'
import Register from '../pages/register/register'
import Center from '../pages/center/center'
import Storeup from '../pages/storeup/list'
import News from '../pages/news/news-list'
import NewsDetail from '../pages/news/news-detail'
import payList from '../pages/pay'

import sheyingshiList from '../pages/sheyingshi/list'
import sheyingshiDetail from '../pages/sheyingshi/detail'
import sheyingshiAdd from '../pages/sheyingshi/add'
import yonghuList from '../pages/yonghu/list'
import yonghuDetail from '../pages/yonghu/detail'
import yonghuAdd from '../pages/yonghu/add'
import taocanleixingList from '../pages/taocanleixing/list'
import taocanleixingDetail from '../pages/taocanleixing/detail'
import taocanleixingAdd from '../pages/taocanleixing/add'
import sheyingtaocanList from '../pages/sheyingtaocan/list'
import sheyingtaocanDetail from '../pages/sheyingtaocan/detail'
import sheyingtaocanAdd from '../pages/sheyingtaocan/add'
import sheyingyuyueList from '../pages/sheyingyuyue/list'
import sheyingyuyueDetail from '../pages/sheyingyuyue/detail'
import sheyingyuyueAdd from '../pages/sheyingyuyue/add'
import genpailiuchengList from '../pages/genpailiucheng/list'
import genpailiuchengDetail from '../pages/genpailiucheng/detail'
import genpailiuchengAdd from '../pages/genpailiucheng/add'
import zuopinjiList from '../pages/zuopinji/list'
import zuopinjiDetail from '../pages/zuopinji/detail'
import zuopinjiAdd from '../pages/zuopinji/add'
import pingjiafankuiList from '../pages/pingjiafankui/list'
import pingjiafankuiDetail from '../pages/pingjiafankui/detail'
import pingjiafankuiAdd from '../pages/pingjiafankui/add'
import newstypeList from '../pages/newstype/list'
import newstypeDetail from '../pages/newstype/detail'
import newstypeAdd from '../pages/newstype/add'
import discusssheyingtaocanList from '../pages/discusssheyingtaocan/list'
import discusssheyingtaocanDetail from '../pages/discusssheyingtaocan/detail'
import discusssheyingtaocanAdd from '../pages/discusssheyingtaocan/add'

const originalPush = VueRouter.prototype.push
VueRouter.prototype.push = function push(location) {
	return originalPush.call(this, location).catch(err => err)
}

//配置路由
export default new VueRouter({
	routes:[
		{
      path: '/',
      redirect: '/index/home'
    },
		{
			path: '/index',
			component: Index,
			children:[
				{
					path: 'home',
					component: Home
				},
				{
					path: 'center',
					component: Center,
				},
				{
					path: 'pay',
					component: payList,
				},
				{
					path: 'storeup',
					component: Storeup
				},
				{
					path: 'news',
					component: News
				},
				{
					path: 'newsDetail',
					component: NewsDetail
				},
				{
					path: 'sheyingshi',
					component: sheyingshiList
				},
				{
					path: 'sheyingshiDetail',
					component: sheyingshiDetail
				},
				{
					path: 'sheyingshiAdd',
					component: sheyingshiAdd
				},
				{
					path: 'yonghu',
					component: yonghuList
				},
				{
					path: 'yonghuDetail',
					component: yonghuDetail
				},
				{
					path: 'yonghuAdd',
					component: yonghuAdd
				},
				{
					path: 'taocanleixing',
					component: taocanleixingList
				},
				{
					path: 'taocanleixingDetail',
					component: taocanleixingDetail
				},
				{
					path: 'taocanleixingAdd',
					component: taocanleixingAdd
				},
				{
					path: 'sheyingtaocan',
					component: sheyingtaocanList
				},
				{
					path: 'sheyingtaocanDetail',
					component: sheyingtaocanDetail
				},
				{
					path: 'sheyingtaocanAdd',
					component: sheyingtaocanAdd
				},
				{
					path: 'sheyingyuyue',
					component: sheyingyuyueList
				},
				{
					path: 'sheyingyuyueDetail',
					component: sheyingyuyueDetail
				},
				{
					path: 'sheyingyuyueAdd',
					component: sheyingyuyueAdd
				},
				{
					path: 'genpailiucheng',
					component: genpailiuchengList
				},
				{
					path: 'genpailiuchengDetail',
					component: genpailiuchengDetail
				},
				{
					path: 'genpailiuchengAdd',
					component: genpailiuchengAdd
				},
				{
					path: 'zuopinji',
					component: zuopinjiList
				},
				{
					path: 'zuopinjiDetail',
					component: zuopinjiDetail
				},
				{
					path: 'zuopinjiAdd',
					component: zuopinjiAdd
				},
				{
					path: 'pingjiafankui',
					component: pingjiafankuiList
				},
				{
					path: 'pingjiafankuiDetail',
					component: pingjiafankuiDetail
				},
				{
					path: 'pingjiafankuiAdd',
					component: pingjiafankuiAdd
				},
				{
					path: 'newstype',
					component: newstypeList
				},
				{
					path: 'newstypeDetail',
					component: newstypeDetail
				},
				{
					path: 'newstypeAdd',
					component: newstypeAdd
				},
				{
					path: 'discusssheyingtaocan',
					component: discusssheyingtaocanList
				},
				{
					path: 'discusssheyingtaocanDetail',
					component: discusssheyingtaocanDetail
				},
				{
					path: 'discusssheyingtaocanAdd',
					component: discusssheyingtaocanAdd
				},
			]
		},
		{
			path: '/login',
			component: Login
		},
		{
			path: '/register',
			component: Register
		},
	]
})
