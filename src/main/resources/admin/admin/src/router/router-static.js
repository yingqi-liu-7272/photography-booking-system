import Vue from 'vue';
//配置路由
import VueRouter from 'vue-router'
Vue.use(VueRouter);
//1.创建组件
import Index from '@/views/index'
import Home from '@/views/home'
import Login from '@/views/login'
import NotFound from '@/views/404'
import UpdatePassword from '@/views/update-password'
import pay from '@/views/pay'
import register from '@/views/register'
import center from '@/views/center'
	import sheyingyuyue from '@/views/modules/sheyingyuyue/list'
	import news from '@/views/modules/news/list'
	import sheyingshi from '@/views/modules/sheyingshi/list'
	import taocanleixing from '@/views/modules/taocanleixing/list'
	import genpailiucheng from '@/views/modules/genpailiucheng/list'
	import sheyingtaocan from '@/views/modules/sheyingtaocan/list'
	import zuopinji from '@/views/modules/zuopinji/list'
	import yonghu from '@/views/modules/yonghu/list'
	import chat from '@/views/modules/chat/list'
	import pingjiafankui from '@/views/modules/pingjiafankui/list'
	import config from '@/views/modules/config/list'
	import discusssheyingtaocan from '@/views/modules/discusssheyingtaocan/list'
	import newstype from '@/views/modules/newstype/list'


//2.配置路由   注意：名字
export const routes = [{
	path: '/',
	name: '系统首页',
	component: Index,
	children: [{
		// 这里不设置值，是把main作为默认页面
		path: '/',
		name: '系统首页',
		component: Home,
		meta: {icon:'', title:'center', affix: true}
	}, {
		path: '/updatePassword',
		name: '修改密码',
		component: UpdatePassword,
		meta: {icon:'', title:'updatePassword'}
	}, {
		path: '/pay',
		name: '支付',
		component: pay,
		meta: {icon:'', title:'pay'}
	}, {
		path: '/center',
		name: '个人信息',
		component: center,
		meta: {icon:'', title:'center'}
	}
	,{
		path: '/sheyingyuyue',
		name: '摄影预约',
		component: sheyingyuyue
	}
	,{
		path: '/news',
		name: '公告信息',
		component: news
	}
	,{
		path: '/sheyingshi',
		name: '摄影师',
		component: sheyingshi
	}
	,{
		path: '/taocanleixing',
		name: '套餐类型',
		component: taocanleixing
	}
	,{
		path: '/genpailiucheng',
		name: '跟拍流程',
		component: genpailiucheng
	}
	,{
		path: '/sheyingtaocan',
		name: '摄影套餐',
		component: sheyingtaocan
	}
	,{
		path: '/zuopinji',
		name: '作品集',
		component: zuopinji
	}
	,{
		path: '/yonghu',
		name: '用户',
		component: yonghu
	}
	,{
		path: '/chat',
		name: '智能AI',
		component: chat
	}
	,{
		path: '/pingjiafankui',
		name: '评价反馈',
		component: pingjiafankui
	}
	,{
		path: '/config',
		name: '轮播图管理',
		component: config
	}
	,{
		path: '/discusssheyingtaocan',
		name: '摄影套餐评论',
		component: discusssheyingtaocan
	}
	,{
		path: '/newstype',
		name: '公告信息分类',
		component: newstype
	}
	]
	},
	{
		path: '/login',
		name: 'login',
		component: Login,
		meta: {icon:'', title:'login'}
	},
	{
		path: '/register',
		name: 'register',
		component: register,
		meta: {icon:'', title:'register'}
	},
	{
		path: '*',
		component: NotFound
	}
]
//3.实例化VueRouter  注意：名字
const router = new VueRouter({
	mode: 'hash',
	/*hash模式改为history*/
	routes // （缩写）相当于 routes: routes
})
const originalPush = VueRouter.prototype.push
//修改原型对象中的push方法
VueRouter.prototype.push = function push(location) {
	return originalPush.call(this, location).catch(err => err)
}
export default router;
