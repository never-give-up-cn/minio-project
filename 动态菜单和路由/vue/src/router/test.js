export const routes = [
    {
        path: '/test',
        name: 'test',
        component: () => import('../views/login/test.vue'),
        meta: { title: 'test' }
    }
];
